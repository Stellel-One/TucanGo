import Layout from "@/components/layout";
import Features from "@/components/sections/home/features";
import Hero from "@/components/sections/home/hero";
import SEO from "@/components/seo";
import { appConfig } from "@/utils/app-config";
import { lazy, Suspense, useEffect, useRef, useState } from "react";

const BusinessAccount = lazy(() => import("@/components/sections/home/business-account"));
const CoreFeatures = lazy(() => import("@/components/sections/home/core-features"));
const Integrations = lazy(() => import("@/components/sections/home/integrations"));
const MobileApp = lazy(() => import("@/components/sections/home/mobile-app"));

const DeferredSection = ({
  children,
  minHeight = 420,
}: {
  children: React.ReactNode;
  minHeight?: number;
}) => {
  const ref = useRef<HTMLDivElement>(null);
  const [visible, setVisible] = useState(false);

  useEffect(() => {
    if (visible) return;
    const el = ref.current;
    if (!el || typeof IntersectionObserver === "undefined") {
      setVisible(true);
      return;
    }
    const observer = new IntersectionObserver(
      (entries) => {
        if (entries.some((e) => e.isIntersecting)) {
          setVisible(true);
          observer.disconnect();
        }
      },
      { rootMargin: "350px 0px" }
    );
    observer.observe(el);
    return () => observer.disconnect();
  }, [visible]);

  return (
    <div ref={ref} style={visible ? undefined : { minHeight }}>
      {visible ? <Suspense fallback={<div style={{ minHeight }} />}>{children}</Suspense> : null}
    </div>
  );
};

const Home = () => {
  const heroRef = useRef<HTMLElement>(null);
  const metaTitle = "TucanGo — Movilidad segura en Florencia";
  const metaDescription =
    "Movilidad segura en Florencia, Caquetá con respaldo de la Universidad de la Amazonia. Motoristas verificados con SOAT vigente, PIN de abordaje y tarifas transparentes.";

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
        <DeferredSection minHeight={620}>
          <CoreFeatures />
        </DeferredSection>
        <DeferredSection minHeight={640}>
          <MobileApp />
        </DeferredSection>
        <DeferredSection minHeight={640}>
          <BusinessAccount />
        </DeferredSection>
        <DeferredSection minHeight={720}>
          <Integrations />
        </DeferredSection>
      </Layout>
    </>
  );
};

export default Home;
