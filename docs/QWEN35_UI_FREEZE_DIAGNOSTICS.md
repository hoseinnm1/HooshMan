# Qwen3.5 GGUF UI-freeze diagnostics

## Purpose

Investigate the reported 52,036 ms Choreographer frame gap without changing model weights, model catalog contents, inference parameters, or installed app data. This work adds observation only; it does not claim that the historical 52,036 ms event has already been reproduced.

## Evidence already present in the application

- GGUF model initialization and streaming generation are called from coroutine paths using `Dispatchers.IO` in `ChatInferenceManager` and `LlamaCppEngine`.
- `LlamaCppEngine` performs native initialization outside its lifecycle monitor. The native call remains synchronous on its calling worker thread.
- `generateMultimodalStream` is a suspending function with `withContext(Dispatchers.IO)`; its native generation call is synchronous until native generation returns.
- `BenchmarkFrames` uses Android `Choreographer`. A 52,036 ms maximum frame interval is evidence that no subsequent frame callback was observed for that interval. By itself it does not prove that the main thread was blocked for the entire interval: CPU starvation, process suspension, display lifecycle, or benchmark instrumentation may also contribute.
- Native callback metrics already expose prefill duration, decode duration, generated token count, and prompt token counters. These should be retained separately from wall-clock JNI duration.
- Vulkan numerical validation failure disqualifies Vulkan in the benchmark. That is a policy outcome, not proof of missing device Vulkan support, a driver defect, GPU OOM, or a JNI failure.

## Instrumentation added

### Private diagnostic journal

`Qwen35PerformanceDiagnostics.kt` writes best-effort events to:

`Android/data/com.hooshman.ai/files/diagnostics/qwen35_ui_freeze.txt`

The file is in the app's external-files directory when Android provides it, otherwise the app-private files directory is used. Each event records elapsed realtime nanoseconds, phase, wall duration (for end events), current thread name/id, main-thread flag, PID, process thread count from `/proc/self/status`, available system RAM, low-memory flag, Java heap/free heap, total process PSS, and a snapshot of per-core `/proc/stat` CPU counters.

CPU counters are cumulative snapshots, not per-core utilization percentages. Utilization must be calculated from two samples per core; do not interpret a single line as a percentage. The journal is best-effort and swallows diagnostic I/O errors so it cannot fail inference.

### Native boundary timing

`LlamaCppEngine` now records start/end events around native GGUF model initialization and native streaming generation. The event captures the actual caller thread and process-resource snapshot. This directly tests whether these native boundaries are reached on the main thread in a real device run.

### Frame-gap visibility

`BenchmarkFrames` still records frame intervals for the benchmark and now emits a Logcat warning for gaps of at least one second, including the CPU/GPU benchmark phase and callback thread. It counts gaps at 100, 500, and 1,000 ms and tracks the maximum gap. A frame gap is not labelled as a confirmed ANR.

## Required device experiment

1. Install a build from this branch only after the APK signature and upgrade compatibility have been verified. Do not uninstall the existing app merely to run diagnostics.
2. Run the same Qwen3.5 0.8B GGUF benchmark with the same model SHA-256, context, batch, thread and prefill-thread settings as the original test. Record those exact values with the result.
3. Preserve the diagnostic journal and Logcat around the run. Include Android version, device model, app version/build type, model file length and SHA-256.
4. Capture Android ANR traces / bug report if the system actually reports an ANR. A long Choreographer gap alone is not an ANR.
5. Compare load and generation start/end events with frame-gap warnings. If the native event thread is `main`, investigate a main-thread call path. If it is a worker thread while frame gaps align with high CPU counters, investigate CPU saturation / scheduling. If PSS or low-memory indicators spike, investigate memory pressure. If no corresponding long native interval exists, investigate benchmark lifecycle and display/process suspension.
6. For per-core CPU utilization, collect at least two `/proc/stat` snapshots separated by a known interval and compute delta busy/total ticks per core. The current diagnostic event is a snapshot only.
7. For Vulkan, retain the exact validator reason, device/driver identity, requested backend, actual backend from native metadata, GPU layer count, and any allocation/driver error. Keep numerical validation failure separate from initialization failure and CPU fallback.

## Interpretation rules

- Cold first-token latency is not model-load time. It includes load plus prompt processing until the first generated token.
- Native wall duration is not a prefill/decode split. Use native callback metrics for `prefillDurationMs` and `decodeDurationMs`.
- A 52,036 ms maximum frame gap must be reported as a frame gap until main-thread traces establish a blocked-main-thread interval.
- Do not use the proposed `./qwen35 --run-anr` or `--run-lock-free` commands unless an actual executable and those flags are verified in this repository. No such CLI interface is established by this document.
- Do not change context length, thread counts, GPU backend policy, or model files during the initial reproduction. Change one variable at a time only after a baseline is captured.

## Current status and limitations

Instrumentation has been added to the branch, but the original 52,036 ms event has not been reproduced by this code change. The report does not yet include a dedicated prefill/decode callback journal row or a complete ANR trace. The native boundary records identify the calling thread, but cannot independently prove which native worker cores executed llama.cpp kernels. Actual per-core utilization requires delta sampling. Device-side evidence is still required to identify the root cause.
