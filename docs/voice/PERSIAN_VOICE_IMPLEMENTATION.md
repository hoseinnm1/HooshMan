# Persian voice implementation decision

Status: investigation in progress. This document records verified constraints; it does not claim Persian TTS is implemented.

## Current implementation findings

- Input ASR is being moved from `Xenova/whisper-tiny.en` to multilingual `Xenova/whisper-tiny`.
- The current output engine, TinyVoca, is not a Persian TTS path. Its 76-symbol vocabulary and fallback grapheme-to-phoneme rules are English-oriented (Latin letter cases and English phonemes). Persian script does not map to its supported phoneme inventory.
- Therefore, do not route Persian text through TinyVoca and report success. Preserve TinyVoca for supported English output until a language-aware router is implemented.

## Persian TTS candidates

### Candidate A — Sherpa-ONNX + Piper Persian Gyro medium

- Sherpa-ONNX publishes a Persian `vits-piper-fa_IR-gyro-medium` model page.
- The official page provides an Android TTS Engine APK for arm64-v8a and a Kotlin Android source project.
- The documented VITS configuration uses the model ONNX file, tokens file, and `espeak-ng-data`; the page demonstrates synthesis from a Persian paragraph.
- Documented sample rate: 22,050 Hz; one speaker.
- This is the lowest-risk first integration candidate because the runtime, Android example, and Persian model path are documented together.

### Candidate B — Mana Persian Piper medium

- `MahtaFetrat/Mana-Persian-Piper` declares Persian fa-IR, Piper medium, MIT license, and a 63.5 MB ONNX model.
- Its model card demonstrates Persian synthesis with Piper.
- The model card recommends context-aware phonemization (including ezafe-aware handling). Sherpa-ONNX integration is not yet verified for this model; do not assume the model alone is a drop-in replacement.

## Integration constraints to resolve before adding dependencies

1. The app already packages `com.microsoft.onnxruntime:onnxruntime-android:1.32.0`. Sherpa-ONNX also uses native ONNX Runtime components. Verify ABI packaging, JNI loading, and native-library collision behavior before selecting an AAR or source-build route.
2. The current app targets arm64-v8a only. Any new runtime must package the matching ABI and must not silently add unnecessary ABIs.
3. Keep model binaries out of the APK. Download the selected model into the app's managed model directory, pin immutable revisions or release assets, verify SHA-256, and support interrupted-download recovery.
4. Run inference off the main thread; stream/play PCM without blocking the UI; unload native sessions under memory pressure.
5. Preserve English TinyVoca output as a separate route. Add language-aware routing and never send Persian text to the English phonemizer.
6. Before choosing a default Persian voice, compare naturalness, pronunciation (especially ezafe, colloquial phrases, names, numbers, and ZWNJ), first-audio latency, real-time factor, RAM, and output stability on the S22 Ultra.

## Acceptance tests

- Persian: greetings, colloquial sentences, mixed Persian/English, numbers, dates, names, punctuation, and ZWNJ.
- English: existing TinyVoca path remains functional.
- Audio: valid non-empty PCM at the model's sample rate, no clipping, no truncation, and playback completion callback.
- Performance: measure cold-start and warm inference separately; do not publish speed claims before device measurement.
- Failure behavior: missing/corrupt model, low memory, cancellation, and interrupted download produce a clear recoverable state.

## Current status

- Persian ASR: multilingual Whisper implementation is in PR #4. CI run #104 passed compilation, unit tests, lint, and APK packaging; this does not establish real-device Persian recognition. A follow-up correction now evaluates no-speech probability from the initial SOT logits, with regression tests.
- Persian TTS: not implemented or device-tested yet.
- No PR is merged.
