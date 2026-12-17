# Hugging Face / Android Integration Audit

Status: in progress. This document is an evidence log, not an approval to ship models. No model weights are bundled in the APK. Any candidate must pass license, artifact-integrity, Android runtime, memory, Persian-quality, and regression checks before catalog or runtime integration.

## Existing HooshMan capabilities confirmed from source

- Native GGUF / llama.cpp inference exists.
- LiteRT-LM, MediaPipe task models, ONNX Runtime, and Candle/Rust runtime paths exist.
- Hardware policy already budgets CPU threads and has recovery steps for memory/backend failures.
- Starter model recommendation currently uses RAM thresholds and a fixed preferred-ID list; it is not the same as dynamic per-request runtime selection.
- Voice stack already contains Silero VAD, Whisper Tiny EN ONNX, TinyVoca ONNX TTS, and a phonemizer. TinyVoca is not the same model release as tiny-ava v2.
- Persian Android resource file currently contains only app name and ten model-import error strings. Main Compose screens contain many hard-coded English strings; adding unused resource entries alone will not complete localization.
- Update-check implementation points to the HooshMan GitHub repository. Visible legacy Solus labels and stale service comments were corrected; internal compatibility identifiers and old shared-chat import support remain unchanged to avoid breaking existing data.

## Candidate review

| Candidate | Publicly documented facts | Current assessment | Required before integration |
|---|---|---|---|
| MohammadBeigi/Qwen3.5-0.8B-Persian-Agent-GGUF | Apache-2.0; Q4_K_M 533 MB (SHA-256 `da5b39e0…888a11a8`), Q8_0 812 MB (SHA-256 `c890c462…c2f8ecf0`); immutable revision `ba16093dcc2fda1f9e47dd23b5bca0787b646e3f`; model card reports 1 GB / 1.5 GB approximate minimum RAM. | Runtime architecture is present in the pinned llama.cpp source (`qwen35.cpp`); classic unfused GGUF layout is advertised for mobile. The version 17 catalog/recommender now registers both quantizations and prefers Q8 for high-RAM Persian locales, Q4 for mid-range Persian locales. | Real-device load, tool-call, latency, thermal, and Persian quality tests remain mandatory. Catalog registration does not mean the model has been run on the user's phone. |
| givia/whisper-large-v3-turbo-persian-gguf | CC-BY-4.0; Q4_K_M 536 MB, Q5_K_M 620 MB, Q6_K 693 MB, Q8_0 886 MB; reported mean WER 12.5% on its published test subsets; model is intended for transcribe.cpp. | Not a drop-in replacement for the app's current Whisper Tiny EN ONNX path. It is a large ASR specialist and requires a compatible Android inference path plus attribution. | Verify transcribe.cpp/whisper.cpp runtime feasibility, license attribution, file hash, latency, thermal and memory cost; compare against a Persian ONNX option before choosing. |
| mehdi-hf/tiny-ava v2 | CC-BY-4.0; 8.2M parameters; 34.4 MB ONNX; Persian/English; model card reports CPU execution and Android use. | Strong candidate for offline Persian TTS. Existing TinyVoca engine is related in concept but currently downloads a different tiny-voca ONNX model; compatibility is not established. | Inspect ONNX input/output tensor contract, voice IDs, phoneme inventory, sample rate and duration outputs; adapt behind a separate engine adapter and preserve existing TinyVoca fallback. |
| mehdi-hf/persian-g2p-tiny | MIT; 8.26M parameters; model card reports a 16 MB model and explicit ezafe / kasra handling. | Potential companion for tiny-ava, but model format/runtime compatibility with current Kotlin phonemizer is not established. | Confirm actual downloadable ONNX artifact or feasible conversion, tokenizer/phoneme mapping and license notices; compare against existing rule/lexicon phonemizer. |
| Horizon-Labs/multilingual-embedding-small | Apache-2.0; 141M parameters; quantized ONNX file reported at 269 MB; 1024-dimensional dense vectors; 512-token maximum; approximately 90 languages. | Potential RAG upgrade, but it only reproduces BGE-M3 dense vectors, not sparse or ColBERT outputs. Existing embedding engine and stored index compatibility must be checked. | Confirm exact ONNX graph, tokenizer, pooling/normalization, quantized file hash and embedding dimension; benchmark Persian retrieval; do not silently mix vectors with existing index. |
| SmolVLM2-500M | Candidate from prior user request; complete artifact/license/runtime facts not yet verified in this audit. | Pending. | Check exact repo, license, ONNX/Transformers support, image preprocessing, memory and Android viability. |
| Qwen2.5-VL-3B-Instruct | Candidate from prior user request; complete artifact/license/runtime facts not yet verified in this audit. | Pending. | Find a mobile-compatible quantization/runtime; verify vision preprocessing and actual peak RAM. |
| ParisaOCR | Candidate from prior user request; exact repo/artifact/license/runtime not yet verified. | Pending. | Verify model identity, OCR language quality, ONNX/TFLite availability, size and license. |
| WeightedAI Persian OCR | Candidate from prior user request; exact repo/artifact/license/runtime not yet verified. | Pending. | Verify model identity, OCR language quality, ONNX/TFLite availability, size and license. |
| Taraneh-WMedium | Candidate from prior user request; exact model card/artifact/runtime not yet verified. | Pending. | Verify whether it is TTS, its license, voice quality, artifact format and Android runtime. |
| Solen 1 Agent | Candidate from prior user request; exact repo/artifact/license/runtime not yet verified. | Pending. | Verify source, model/runtime requirements, license, security and actual Android value. |
| Persian TTS VITS | Architecture family requested for review; no specific repo pinned. | Pending. | Select a maintained Persian checkpoint and verify ONNX export, voice rights, license and resource use. |
| Common Voice Persian / Persian Conversational Audio / Persian-Farsi-Speech | Dataset families requested for review. | Training/evaluation data only, not APK runtime assets. | Verify exact dataset cards, licenses, splits and consent/attribution; use only for evaluation or explicitly approved fine-tuning. |

## Other Hugging Face tools requested

Review Transformers, Transformers.js, smolagents, PEFT, TRL, Datasets, Diffusers, Jobs, Spaces, Inference Providers/Endpoints, and Hugging Face MCP. These are development/cloud tools, not automatically Android dependencies. Each must be mapped to a concrete HooshMan feature and security/privacy requirement before use.

## Integration gates

1. No weights bundled in APK; model downloads remain explicit user actions.
2. Pin immutable repository revision and verify SHA-256 plus exact artifact size.
3. Verify license and required attribution before shipping.
4. Verify actual Android ARM64 runtime support and tensor/tokenizer contracts.
5. Measure peak RAM, cold-start, tokens/sec or real-time factor, battery/thermal behavior.
6. Add automated tests and preserve existing models as fallback.
7. Build debug and release APK; check package ID/version, APK structure/size, signing certificate compatibility with the installed app.
8. Do not merge or publish the version PR, and do not ask the user to install, until all release gates pass.

## Current release hold

PR #2 (7.0.10 / versionCode 17) currently contains only the version bump. It remains a draft and must stay unmerged while implementation and verification are in progress. The CI run must finish before its build result is reported.

## Additional findings from the next review pass

- **SmolVLM2-500M-Video-Instruct:** Apache-2.0, but the published ONNX merged decoder alone is 1.45 GB; the model card reports about 1.8 GB GPU RAM for video inference. This is not a small-phone drop-in. Keep it out of the default model catalog; consider only an opt-in high-memory experiment after end-to-end image/video runtime testing.
- **Qwen2.5-VL-3B-Instruct GGUF:** the ggml-org quantization is Apache-2.0; Q4_K_M is about 1.93 GB, Q8_0 3.29 GB, F16 6.18 GB. It requires the matching vision projector and a compatible multimodal GGUF path. Candidate for optional high-memory devices, not a safe default; exact Android peak memory and projector download must be tested.
- **WeightedAI/Persian_OCR:** Apache-2.0, CNN + Transformer with CTC; published weights are PyTorch `.bin` plus vocabulary and Python source, not a ready Android ONNX/TFLite package. Not directly integrable into the existing ONNX path without conversion and validation.
- **ParisaOCR:** the Python package preview reports two model assets totaling about 22 MB and CPU operation, but depends on Python/Kraken/PyTorch/Poppler for the documented workflow. A specific Hugging Face model artifact and Android-native inference package still need verification; do not treat the Python package as Android-compatible.
- **Taraneh-WMedium:** this is Persian automatic speech recognition (Whisper Medium fine-tune), not TTS. License is MIT with a requirement to retain the notice and original Whisper MIT notice. It is a larger ASR alternative, and the documented fast path is CTranslate2/Transformers rather than the app's current Whisper Tiny EN ONNX path.
- **Solen 1 Agent:** Apache-2.0; 24.7B parameters, 15.5 GB Q4_K_M GGUF plus a separate 0.88 GB vision projector. It is not suitable for the phone's default local model catalog. Its OpenAI-compatible hosted API is a possible optional cloud provider, subject to authentication, cost, privacy and endpoint availability checks.
- **Common Voice Persian:** a surfaced Common Voice 21 Persian mirror reports 58.78 hours / 51,065 clips, but the exact mirror's dataset-card license/redistribution terms must be checked before any training or redistribution. Dataset use is for evaluation/training, not APK inclusion.
- **Persian Conversational Audio Raw:** 751.22 hours / 195,937 recordings / 30.77 GB; its card indicates research-commercial approval is required. Not a freely redistributable model asset.
- **Persian-Farsi Conversational Speech:** 500 hours, but the card says audio is not hosted publicly and is commercially licensed; samples require request. Do not use without the relevant license/permission.

## Branding cleanup checkpoint

- Updated stale visible settings labels from About Solus / Solus Bench Rating Button to HooshMan on the version 17 branch.
- Updated stale Solus wording in UpdateCheckJobService comments to HooshMan.
- Legacy internal component/class names and the old .soluschat import handler were not renamed because they are compatibility/code identifiers, not visible branding; renaming them without a migration would risk breaking old shared-chat files.


## Other requested open-source projects

| Project | License and architecture | HooshMan decision |
|---|---|---|
| Zhou-Shilin/Aether | GPL-3.0; Android/Kotlin multi-provider agent app with MCP and Termux integration. Its build also includes PostHog analytics. | Do not copy its code into the Apache-2.0 HooshMan app without a deliberate license change. Use architecture ideas only; do not adopt telemetry. |
| muzhou07/DroidAgent | MIT; Android/Kotlin app with a separate pure-Kotlin agent module, OpenAI-compatible streaming client, MCP HTTP client, tool policy and tests. | Best candidate for selected provider/agent patterns. No code has been copied yet; compare with existing HooshMan ChatInferenceManager, MCP client and AndroidSkillServices before extracting anything. Preserve MIT notices if code is reused. |
| 51bodila/all-uncensored-ai | MIT; Python CLI built around Ollama. Android guide recommends PocketPal and a simple RAM-based model-size cap; its phone recommendations are not device benchmarks. | Do not package Python/Ollama in HooshMan. Adapt the RAM/free-storage selection ideas only; do not adopt uncensored model rankings as the default Persian assistant model ranking. |

## tiny-ava Persian TTS candidate

- The upstream Android implementation is Kotlin and Apache-2.0, using ONNX Runtime.
- The Tiny Ava v2 ONNX model is CC-BY-4.0, 36,034,045 bytes, SHA-256 `ee49d4f51882cd7acbcd28ce7ace570e47897018d03db410b6b883bcc818bed2`, pinned HF revision `d1064f5a0b57a04b6d540588e0824e6ce259a7ab`.
- The companion Persian G2P ONNX encoder (3,459,754 bytes) and decoder (5,305,604 bytes) are MIT-licensed model artifacts from the Tiny Ava Android repository, pinned at commit `188fd27c7df8a3672f06ccc172885916256b87e6`. Encoder SHA-256: `aa22db88525e657f1c1d44ba55ebb1e7e08d8693dcc6a5a22a5c053b518a600f`. Decoder SHA-256: `8d6635098a78d9c3c6af4fb0d01f7b6a5f3d4396fc10b0e61959b384c237a4bc`.
- This is a promising Android-native Persian TTS path, but it is not integrated into HooshMan yet. It must remain a separately downloaded optional voice model; do not bundle the weights in the APK. The engine adapter, tensor contract, playback path, attribution, and Persian pronunciation tests are still required.

## Local/cloud switching status

HooshMan currently has local inference backends, a local API server and MCP connections. Those are not equivalent to a general cloud LLM provider. A provider-agnostic OpenAI-compatible cloud inference path is not implemented yet. A future implementation must be opt-in, clearly disclose that prompts leave the device, require HTTPS for remote hosts, and store credentials securely. No cloud provider key is bundled.

## Persian UI status

The Settings, Chat and Model Manager Compose screens still contain many hard-coded English labels. The current version is not fully Persianized. A central Persian UI translation layer and screen-by-screen verification remain release blockers.
