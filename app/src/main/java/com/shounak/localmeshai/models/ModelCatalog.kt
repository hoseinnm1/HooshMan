package com.shounak.localmeshai.models

/**
 * HooshMan's curated on-device catalog.
 *
 * Qwen3.5 0.8B Persian Agent Q8_0 is the only bundled local text/chat model.
 * Image-generation engines remain available and are not changed by this chat-model selection.
 */
object ModelCatalog {
    val defaultModels = listOf(
        // Sole curated local text model: Persian chat + agent/tool-call fine-tune.
        ModelInfo(
            id = "qwen35_persian_agent_q8_gguf",
            name = "Qwen3.5 0.8B Persian Agent (GGUF Q8_0)",
            size = "812 MB",
            status = ModelStatus.NotDownloaded,
            type = ModelType.Text,
            fileName = "Qwen3.5-0.8B-Persian-Agent-Q8_0.gguf",
            description = "Persian-first 0.8B chat and tool-calling model. Q8_0 is the near-lossless variant; model card estimates 1.5 GB minimum RAM. Real-device benchmark is still required.",
            backend = "llama.cpp GGUF (Qwen3.5 qwen35)",
            deviceTarget = "8 GB+ RAM; 2.4 GB free RAM recommended",
            url = hf("MohammadBeigi/Qwen3.5-0.8B-Persian-Agent-GGUF", "Qwen3.5-0.8B-Persian-Agent-Q8_0.gguf", revision = "ba16093dcc2fda1f9e47dd23b5bca0787b646e3f"),
            modelPageUrl = "https://huggingface.co/MohammadBeigi/Qwen3.5-0.8B-Persian-Agent-GGUF",
            isRecommended = true,
            contextWindowTokens = 4096,
            sha256 = "c890c462eba491ffc6121086f1ed05b97fe967351ce6e6eed46dc767c2f8ecf0",
            expectedFileSizeBytes = 812_000_000L // Rounded Hugging Face size; downloader applies a bounded tolerance.
        ),
        // Preserve independent image-generation models.
        com.shounak.localmeshai.ai.image.OnnxT2iCatalog.createCatalogModelInfo(),
        com.shounak.localmeshai.ai.image.StableDiffusionCatalog.createCatalogModelInfo(),
        com.shounak.localmeshai.ai.image.bonsai.BonsaiCatalog.createCatalogModelInfo()
    )
    
    private fun hf(repo: String, file: String, revision: String = "main"): String {
        return "https://huggingface.co/$repo/resolve/$revision/$file?download=true"
    }
}
