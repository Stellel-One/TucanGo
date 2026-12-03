import Container from "@/components/container";
import { Badge } from "@/components/ui/badge";
import { Button } from "@/components/ui/button";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { StaggerContainer } from "@/components/ui/motion/stagger";
import { AnimatePresence, motion } from "framer-motion";
import { ArrowRight, MapPin } from "lucide-react";
import { useState } from "react";

const BusinessAccount = () => {
  const [activeTab, setActiveTab] = useState(0);

  const tabs = [
    {
      icon: "/images/icons/bank.svg",
      title: "Estudiante / Pasajero",
      badge: "Modo Pasajero",
      heading: "Viaja seguro por toda Florencia con PIN y tarifa clara",
      description:
        "Solicita un viaje desde cualquier punto de la ciudad, verifica la placa y el SOAT del conductor antes de subir, confirma con tu PIN de 4 dígitos y califica la experiencia.",
      image: "/images/tucango/tucan-estudiante-pin-clean.webp",
      imageAlt: "Estudiante TucanGo con celular y casco 3D",
      bgImage: "/images/tucango/campus/sede-porvenir-sat.webp",
      bgLabel: "Sede Porvenir · Florencia, Caquetá",
      link: "https://tucango.stellel.com",
    },
    {
      icon: "/images/icons/growth-arrow.svg",
      title: "Motorista \"Tucán\"",
      badge: "Modo Conductor",
      heading: "Formaliza tus viajes con respaldo universitario",
      description:
        "Recibe solicitudes en vivo en el radar de Florencia, gestiona tus pagos por Efectivo, Nequi o Daviplata y construye tu reputación como Tucán verificado.",
      image: "/images/tucango/tucan-moto-llegando-clean.webp",
      imageAlt: "Tucán motorista llegando en moto 3D",
      bgImage: "/images/tucango/campus/sede-centro-sat.webp",
      bgLabel: "Centro · Florencia, Caquetá",
      link: "https://tucango.stellel.com",
    },
    {
      icon: "/images/icons/globe.svg",
      title: "Admin / Bienestar",
      badge: "Bienestar Universitario",
      heading: "Verificación, auditoría y trazabilidad interna",
      description:
        "La Universidad actúa como garante de verificación de documentos (cédula, placa y SOAT vigente) y trazabilidad de viajes para la seguridad de la comunidad.",
      image: "/images/tucango/tucan-admin-bienestar-clean.webp",
      imageAlt: "Tucán Admin de Bienestar Universitario 3D",
      bgImage: "/images/tucango/campus/campus-corridor.webp",
      bgLabel: "Bienestar Universitario · Uniamazonia",
      link: "https://tucango.stellel.com",
    },
  ];

  return (
    <section className="md:pt-20 xl:pt-28 pt-12 md:pb-20 xl:pb-28 pb-12" id="business-account">
      <Container className="space-y-12 xl:space-y-16">
        {/* Top Tabs Section */}
        <div className="flex justify-center w-full">
          <motion.div
            initial={{ opacity: 0, y: 20 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true }}
            transition={{ duration: 0.5 }}
            className="w-full grid grid-cols-1 sm:grid-cols-3 gap-2 p-1.5 bg-[#F5F5F7] rounded-[18px]"
          >
            {tabs.map((tab, index) => {
              const isActive = activeTab === index;
              return (
                <button
                  key={index}
                  onClick={() => setActiveTab(index)}
                  className={`
                    flex items-center gap-3 sm:gap-4 p-2.5 sm:p-3 rounded-[14px] transition-all duration-300 w-full justify-start text-left
                    ${
                      isActive
                        ? "bg-white shadow-sm text-zinc-950 font-semibold"
                        : "bg-transparent text-zinc-600 hover:bg-white/60"
                    }
                  `}
                >
                  <div className="shrink-0 w-9 h-9 sm:w-10 sm:h-10">
                    <img src={tab.icon} alt={tab.title} width="40" height="40" loading="lazy" />
                  </div>
                  <span className="font-semibold text-sm sm:text-base">{tab.title}</span>
                </button>
              );
            })}
          </motion.div>
        </div>

        {/* Main Content Section */}
        <div className="flex flex-col lg:flex-row justify-between lg:items-center gap-8 lg:gap-16">
          {/* Left Side - Text Content */}
          <div className="flex flex-col lg:max-w-[420px]">
            <AnimatePresence mode="wait">
              <StaggerContainer key={activeTab} className="flex flex-col">
                <AnimateOnView once blur className="md:mb-4 mb-2">
                  <Badge variant="default" className="text-sm">
                    {tabs[activeTab].badge}
                  </Badge>
                </AnimateOnView>

                <AnimateOnView once blur delay={0.15}>
                  <h2
                    className="text-2xl sm:text-4xl font-extrabold tracking-tight text-zinc-950 md:mb-5 mb-3 leading-[1.15]"
                    style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
                  >
                    {tabs[activeTab].heading}
                  </h2>
                </AnimateOnView>

                <AnimateOnView once blur delay={0.25}>
                  <p className="text-sm sm:text-base md:text-lg text-zinc-700 font-medium md:mb-8 mb-5 leading-relaxed">
                    {tabs[activeTab].description}
                  </p>
                </AnimateOnView>

                <AnimateOnView once delay={0.35}>
                  <Button size="lg" className="w-full sm:w-auto" asChild>
                    <a href="/app">
                      Probar en TucanGo
                      <ArrowRight className="w-5 h-5" />
                    </a>
                  </Button>
                </AnimateOnView>
              </StaggerContainer>
            </AnimatePresence>
          </div>

          {/* Right Side - 3D Clay Character Showcase over Uniamazonia Campus Background */}
          <div className="relative flex items-center justify-center min-h-[300px] sm:min-h-[400px] lg:min-h-[500px] p-5 sm:p-8 max-w-[691px] w-full mx-auto lg:mx-0 rounded-2xl sm:rounded-[32px] overflow-hidden border border-emerald-500/25 shadow-xl bg-zinc-950">
            <AnimatePresence mode="wait">
              <motion.div
                key={`bg-${activeTab}`}
                initial={{ opacity: 0, scale: 1.06 }}
                animate={{ opacity: 1, scale: 1 }}
                exit={{ opacity: 0 }}
                transition={{ duration: 0.6 }}
                className="absolute inset-0 z-0 pointer-events-none"
              >
                <img
                  src={tabs[activeTab].bgImage}
                  alt={tabs[activeTab].bgLabel}
                  className="w-full h-full object-cover opacity-55"
                />
                <div className="absolute inset-0 bg-gradient-to-t from-black/85 via-emerald-950/45 to-black/45" />
              </motion.div>
            </AnimatePresence>

            <AnimatePresence mode="wait">
              <motion.div
                key={activeTab}
                initial={{ opacity: 0, scale: 0.9, y: 18 }}
                animate={{ opacity: 1, scale: 1, y: 0 }}
                exit={{ opacity: 0, scale: 0.92, y: -18 }}
                transition={{ duration: 0.4, ease: [0.21, 0.47, 0.32, 0.98] }}
                className="relative z-10 flex items-center justify-center w-full"
              >
                <img
                  src={tabs[activeTab].image}
                  alt={tabs[activeTab].imageAlt}
                  className="max-h-[240px] sm:max-h-[320px] lg:max-h-[380px] w-auto object-contain animate-float drop-shadow-[0_26px_42px_rgba(0,0,0,0.55)]"
                />
              </motion.div>
            </AnimatePresence>

            {/* Campus location pill */}
            <div className="absolute bottom-4 left-4 z-20 inline-flex items-center gap-1.5 rounded-full bg-black/70 border border-white/15 px-3.5 py-1.5 text-xs font-semibold text-white/90 backdrop-blur-md">
              <MapPin className="w-3.5 h-3.5 text-emerald-400" />
              <span>{tabs[activeTab].bgLabel}</span>
            </div>
          </div>
        </div>
      </Container>
    </section>
  );
};

export default BusinessAccount;
