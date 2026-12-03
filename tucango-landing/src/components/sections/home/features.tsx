import Container from "@/components/container";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { motion, useScroll, useTransform } from "framer-motion";
import { useEffect, useRef, useState } from "react";
import { Card, CardContent } from "../../ui/card";

type StepCardItem = {
  id: string;
  type: "step";
  step: string;
  image: string;
  imageAlt: string;
  title: string;
  description: string;
};

type CenterScrollItem = {
  id: string;
  type: "scroll-center";
};

const items: (StepCardItem | CenterScrollItem)[] = [
  {
    id: "paso-1",
    type: "step",
    step: "Paso 1",
    image: "/images/tucango/tucan-estudiante-pin-clean.png",
    imageAlt: "Estudiante pidiendo un Tucán desde su celular",
    title: "Pide tu Tucán",
    description: "Elige tu sede y destino en el celular con tarifa estudiantil clara antes de confirmar.",
  },
  {
    id: "paso-2",
    type: "step",
    step: "Paso 2",
    image: "/images/tucango/tucan-moto-llegando-clean.png",
    imageAlt: "Motorista Tucán verificado en camino",
    title: "Tu Tucán va en camino",
    description: "Un motorista verificado con placa y SOAT vigente acepta y llega a tu punto.",
  },
  {
    id: "tucan-scroll-center",
    type: "scroll-center",
  },
  {
    id: "paso-3",
    type: "step",
    step: "Paso 3",
    image: "/images/tucango/tucan-moto-llegada-clean.png",
    imageAlt: "Llegada segura confirmada en TucanGo",
    title: "Valida PIN y llega seguro",
    description: "Confirma tu PIN de 4 dígitos, paga en Efectivo, Nequi o Daviplata y califica.",
  },
  {
    id: "paso-4",
    type: "step",
    step: "Paso 4",
    image: "/images/tucango/tucan-admin-bienestar-clean.png",
    imageAlt: "Bienestar Universitario verificando y auditando viajes",
    title: "Respaldo y Auditoría",
    description: "Bienestar Universitario garantiza trazabilidad, reputación y verificación interna.",
  },
];

const Features = ({ heroRef }: { heroRef?: React.RefObject<HTMLElement> | null }) => {
  const sectionRef = useRef<HTMLElement>(null);
  const lottieContainerRef = useRef<HTMLDivElement>(null);
  const [offset, setOffset] = useState({ x: 0, y: 0 });
  const [isDesktop, setIsDesktop] = useState(false);

  useEffect(() => {
    const checkDesktop = () => {
      setIsDesktop(window.innerWidth >= 1024);
    };
    checkDesktop();
    window.addEventListener("resize", checkDesktop);
    return () => window.removeEventListener("resize", checkDesktop);
  }, []);

  const { scrollYProgress } = useScroll({
    target: sectionRef,
    offset: ["start end", "start start"],
  });

  useEffect(() => {
    const calculateOffset = () => {
      if (!heroRef?.current || !lottieContainerRef.current) return;

      const heroRect = heroRef.current.getBoundingClientRect();
      const containerRect = lottieContainerRef.current.getBoundingClientRect();

      const heroCenterX = heroRect.left + heroRect.width / 2;
      // Position strictly in the lower visual composition row (below the Hero buttons, never overlapping them)
      const heroCenterY = heroRect.top + heroRect.height * 0.68 + window.scrollY;

      const containerCenterX = containerRect.left + containerRect.width / 2;
      const containerCenterY = containerRect.top + containerRect.height / 2 + window.scrollY;

      setOffset({
        x: heroCenterX - containerCenterX,
        y: heroCenterY - containerCenterY,
      });
    };

    const timeoutId = setTimeout(calculateOffset, 150);
    window.addEventListener("resize", calculateOffset);
    window.addEventListener("scroll", calculateOffset);

    return () => {
      clearTimeout(timeoutId);
      window.removeEventListener("resize", calculateOffset);
      window.removeEventListener("scroll", calculateOffset);
    };
  }, [heroRef]);

  const x = useTransform(scrollYProgress, [0, 1], [offset.x, 0]);
  const y = useTransform(scrollYProgress, [0, 1], [offset.y, 0]);
  // Starts large (2.1x) cleanly in the center of the Hero visual row, lands at 1.0x in the center step card
  const scale = useTransform(scrollYProgress, [0, 1], [2.1, 1]);

  return (
    <section ref={sectionRef} className="md:pt-24 xl:pt-[110px] pt-14 md:pb-24 pb-14 bg-zinc-50/70" id="features">
      <Container className="md:space-y-12 xl:space-y-16 space-y-8">
        {/* Expressive Section Header with Personality */}
        <AnimateOnView className="text-center max-w-[680px] mx-auto">
          <span className="inline-flex items-center gap-2 rounded-full bg-emerald-100 border border-emerald-300/70 px-4 py-1.5 text-xs font-bold uppercase tracking-wider text-emerald-900 mb-4">
            Así funciona TucanGo
          </span>
          <h2
            className="text-[34px] sm:text-[42px] md:text-[50px] font-extrabold leading-[1.1] tracking-tight text-zinc-950"
            style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
          >
            Tu viaje seguro en{" "}
            <span className="italic bg-gradient-to-r from-[#006837] via-[#059669] to-[#E30613] bg-clip-text text-transparent">
              4 pasos
            </span>
          </h2>
          <p className="mt-3 text-base sm:text-lg text-zinc-700 font-medium">
            Desde que pides tu Tucán hasta que llegas a tu destino, cada segundo queda verificado.
          </p>
        </AnimateOnView>

        {/* 5-Card Grid with LARGE 3D Clay Models & High-Contrast Typography */}
        <div className="grid grid-cols-1 xs:grid-cols-2 md:grid-cols-6 lg:grid-cols-5 gap-5 relative">
          {items.map((item, index) => {
            if (item.type === "scroll-center") {
              return (
                <div
                  key={item.id}
                  className="w-full lg:col-span-1 sm:col-span-2 col-span-1 relative z-20"
                >
                  <Card className="h-full flex flex-col justify-between rounded-2xl overflow-visible bg-gradient-to-b from-emerald-50 via-white to-emerald-50/60 border-2 border-emerald-400/70 shadow-md">
                    <CardContent className="h-full flex flex-col items-center justify-between p-5 overflow-visible text-center">
                      <span className="inline-flex items-center rounded-full bg-[#006837] px-3.5 py-1 text-xs font-bold text-white shadow-sm">
                        ¡En Viaje!
                      </span>
                      <div
                        ref={lottieContainerRef}
                        className="w-44 h-44 lg:w-full lg:h-48 my-2 relative flex items-center justify-center"
                      >
                        <motion.div
                          initial={{ opacity: 0 }}
                          animate={{ opacity: 1 }}
                          style={isDesktop ? { x, y, scale } : {}}
                          className="relative z-20 pointer-events-none w-full h-full flex items-center justify-center"
                        >
                          <img
                            src="/images/tucango/tucan-moto-estudiante-clean.png"
                            alt="Tucán en moto con estudiante — TucanGo"
                            className="w-full h-full object-contain drop-shadow-[0_18px_32px_rgba(0,104,55,0.34)]"
                          />
                        </motion.div>
                      </div>
                      <div className="mt-2">
                        <h3 className="text-lg sm:text-xl font-extrabold text-zinc-950">Viaje Seguro</h3>
                        <p className="text-sm sm:text-[15px] text-zinc-700 font-medium mt-1.5 leading-snug">
                          Trazabilidad en vivo desde tu campus hasta tu destino.
                        </p>
                      </div>
                    </CardContent>
                  </Card>
                </div>
              );
            }

            return (
              <AnimateOnView
                key={item.id}
                once
                y={40}
                delay={index * 0.08}
                className={`relative z-10 ${
                  index < 2 ? "lg:col-span-1 sm:col-span-2 col-span-1" : "lg:col-span-1 sm:col-span-3 col-span-1"
                }`}
              >
                <Card className="h-full flex flex-col justify-between rounded-2xl hover-lift bg-white border border-zinc-200/90 shadow-sm">
                  <CardContent className="h-full flex flex-col justify-between p-5 text-center">
                    <div className="flex justify-center mb-2">
                      <span className="inline-flex items-center rounded-full bg-emerald-100 text-emerald-900 px-3.5 py-1 text-xs font-bold">
                        {item.step}
                      </span>
                    </div>
                    <div className="w-full h-44 sm:h-48 flex items-center justify-center my-1">
                      <img
                        src={item.image}
                        alt={item.imageAlt}
                        className="max-h-full max-w-full object-contain drop-shadow-[0_12px_20px_rgba(0,104,55,0.20)]"
                        loading="lazy"
                      />
                    </div>
                    <div className="mt-3 text-left">
                      <h3 className="text-lg sm:text-xl font-extrabold text-zinc-950 mb-1.5 leading-tight">
                        {item.title}
                      </h3>
                      <p className="text-sm sm:text-[15px] text-zinc-700 font-medium leading-relaxed">
                        {item.description}
                      </p>
                    </div>
                  </CardContent>
                </Card>
              </AnimateOnView>
            );
          })}
        </div>
      </Container>
    </section>
  );
};

export default Features;
