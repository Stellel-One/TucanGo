import Layout from "@/components/layout";
import Features from "@/components/sections/home/features";
import Hero from "@/components/sections/home/hero";
import SEO from "@/components/seo";
import { appConfig } from "@/utils/app-config";
import { lazy, Suspense, useRef } from "react";

const BusinessAccount = lazy(() => import("@/components/sections/home/business-account"));
const CoreFeatures = lazy(() => import("@/components/sections/home/core-features"));
const Integrations = lazy(() => import("@/components/sections/home/integrations"));
const MobileApp = lazy(() => import("@/components/sections/home/mobile-app"));

const Home = () => {
  const heroRef = useRef<HTMLElement>(null);
  const metaTitle = "TucanGo — Movilidad estudiantil segura en el campus";
  const metaDescription =
    "Conectamos estudiantes de la Universidad de la Amazonia con motoristas verificados en Florencia, Caquetá. PIN de abordaje, SOAT vigente y tarifas justas.";

  const jsonLd = {
    "@context": "https://schema.org",
    "@type": "SoftwareApplication",
    name: "TucanGo",
    description: metaDescription,
    url: appConfig.url,
    applicationCategory: "TravelApplication",
    operatingSystem: "Web, iOS, Android",
  };

  return (
    <>
      <SEO
        title={metaTitle}
        description={metaDescription}
        canonicalUrl="/"
        ogType="website"
        jsonLd={jsonLd}
      />
      <Layout hideCta>
        <Hero heroRef={heroRef} />
        <Features heroRef={heroRef} />
        <Suspense fallback={null}>
          <CoreFeatures />
        </Suspense>
        <Suspense fallback={null}>
          <MobileApp />
        </Suspense>
        <Suspense fallback={null}>
          <BusinessAccount />
        </Suspense>
        <Suspense fallback={null}>
          <Integrations />
        </Suspense>
      </Layout>
    </>
  );
};

export default Home;
