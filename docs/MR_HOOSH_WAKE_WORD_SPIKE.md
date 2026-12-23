# MR.HOOSH Wake-Word Feasibility Spike

Status: research/design spike only; no production microphone behavior enabled.

## Product decision under test

- Product/assistant display name candidate: **MR.HOOSH**.
- Spoken wake phrase candidate: **"Mister" / "مستر"** (the user's preferred short form is "MR").
- The wake phrase must only arm the assistant. It must not execute a command until the user speaks a separate request.
- Wake-word listening must be explicitly enabled by the user, visibly indicated, and easy to stop.

## Existing HooshMan voice baseline (audited on 2026-12-21)

The current hands-free voice feature is a foreground, user-opened conversation session:
- `VoiceConversationController` owns the `AudioRecord` capture loop.
- The active pipeline uses Silero VAD, a pre-roll PCM buffer, Whisper Tiny EN ONNX for transcription, and TinyVoca TTS.
- `VoiceConversationController.open()` opens the session and starts capture only after voice assets and the LLM are ready.
- The current manifest declares `RECORD_AUDIO`, but does not declare a microphone foreground-service type/permission for an always-listening service.
- Whisper Tiny EN is English-only; it is not evidence that Persian wake-word recognition will work.
- There is no dedicated wake-word detector in the current voice package.

Do not reuse the existing full Whisper transcription loop as a permanent wake-word detector: it would be unnecessarily expensive for continuous listening and may increase battery/thermal load.

## Candidate detector to evaluate

Evaluate **sherpa-onnx keyword spotting (KWS)** before considering any dependency adoption:
- Its open-vocabulary KWS accepts user-defined words/phrases without retraining the acoustic model.
- The project documents an Android app and Android APIs.
- The currently listed pretrained KWS models include English and Chinese models; Persian quality is not established.
- The first experiment may test the English model against natural "Mister" pronunciations, but it must be reported as an English-model experiment, not Persian support.
- Compare a short wake phrase ("Mister") with a longer phrase ("Hey Mister") because short/common words are more prone to false activations.

Reference: https://k2-fsa.github.io/sherpa/onnx/kws/index.html
Android/API overview: https://github.com/k2-fsa/sherpa-onnx

## Android lifecycle and privacy constraints

- On modern Android, microphone capture continuing while the app is not visible requires a user-noticeable foreground service with the microphone service type and a persistent notification.
- The microphone foreground service must be started while the app has a visible activity and the user has granted RECORD_AUDIO; a background/boot receiver must not silently start it.
- Do not claim that the assistant can listen after reboot, force-stop, or without a persistent user-visible indicator.
- Provide explicit enable/disable controls, notification stop action, microphone permission handling, and a clear active-listening indicator.
- Test screen-off, lock screen, app background, process death, battery saver, and OEM battery restrictions on the user's Samsung device.
- No audio should be uploaded. Wake-word detection should run locally.

Official Android references:
- https://developer.android.com/develop/background-work/services/fgs/service-types#microphone
- https://developer.android.com/develop/background-work/services/fgs/restrictions-bg-start

## Experiment plan (separate branch; do not merge)

1. Establish a detector-only benchmark harness before adding a service or UI.
2. Test "Mister" and "Hey Mister" with multiple speakers, Persian-accented English, quiet room, TV/background speech, music, and noisy-room recordings.
3. Measure false accepts per hour, missed detections, detection latency, CPU use, RAM, battery drain, and thermal impact.
4. Test threshold/hysteresis and require a second explicit speech turn after wake detection.
5. Only if detector metrics pass, prototype a user-started microphone foreground service with a persistent notification.
6. Run Android permission/lifecycle tests on API 36/37 and on the target Samsung phone.
7. Document model license, source revision, exact artifact hashes, size, and redistribution terms before any dependency/model is adopted.

## Acceptance gates

Do not promote this feature unless all are true:
- No unexpected network/audio upload.
- No wake detection while the feature is disabled.
- False-activation rate is acceptable in realistic TV/noise tests.
- Detection latency and battery/thermal use are acceptable on the target phone.
- User can stop listening immediately from the notification and app.
- Android lifecycle restrictions are handled honestly; no silent boot/background microphone start.
- Existing voice conversation mode remains functional and regression tests pass.

## Current conclusion

The concept is technically testable, but "MR" alone is not yet validated as a reliable wake word. The first candidate experiment is the spoken word "Mister", compared against "Hey Mister". No production implementation or new third-party dependency is approved by this spike.
