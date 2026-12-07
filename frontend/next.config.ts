import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  /* config options here */
  experimental: {
    agentFeedback: true,
  },
  cacheComponents: true,
  output: "standalone", // Gera uma versão independente do aplicativo Next.js, incluindo todas as dependências necessárias para execução.
  partialPrefetching: true,
};

export default nextConfig;
