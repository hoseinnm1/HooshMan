# Hugging Face / Android Integration Audit

Status: in progress. This document is an evidence log, not an approval to ship models. No model weights are bundled in the APK. Any candidate must pass license, artifact-integrity, Android runtime, memory, Persian-quality, and regression checks before catalog or runtime integration.

## Existing HooshMan capabilities confirmed from source

- Native GGUF / llama.cpp inference exists.
- LiteRT-LM, MediaPipe task models, ONNX Runtime, and Candle/Rust runtime paths exist.
- Hardware policy already budgets CPU threads and has recovery steps for memory/backend failures.
- Starter model recommendation currently uses RAM thresholds and a fixed preferred-ID list; it is not the same as dynamic per-request runtime selection.
- Voice stack already contains Silero VAD, Whisper Tiny EN ONNX, TinyVoca ONNX TTS, and a phonemizer. TinyVoca is not the same model release as tiny-ava v2.
- Persian Android resource file currently contains only app name and ten model-import error strings. Main Compose screens contain many hard-coded English strings; adding unused resource entries alone will not complete localization.
- Update-check implementation points to the HooshMan GitHub repository. Some service comments/log wording still refer to Solus and should be cleaned up separately from functional update-source verification.

## Candidate review

| Candidate | Publicly documented facts | Current assessment | Required before integration |
|---|---|---|---|
| MohammadBeigi/Qwen3.5-0.8B-Persian-Agent-GGUF | Apache-2.0; GGUF Q4_K_M 533 MB, Q5_K_M 578 MB, Q8_0 812 MB; Persian-first chat/tool calling; model card recommends Q4/Q5 for phones. | Highest-priority chat candidate. The repo has llama.cpp and Qwen3.5 template references, but the exact 0.8B architecture/model file must be validated against the pinned native revision and real device before catalog promotion. | Pin immutable revision; retrieve and verify file SHA-256 and exact byte size; verify tokenizer/chat template/tool-call format; add model-free parser/load tests; test on ARM64 device with RAM/latency and Persian benchmark. |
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