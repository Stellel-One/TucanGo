import Container from "@/components/container";
import { Button } from "@/components/ui/button";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { useIsMobile } from "@/hooks/use-mobile";
import { motion, MotionValue, useScroll, useTransform } from "framer-motion";
import { ArrowRight } from "lucide-react";
import { useMemo, useRef } from "react";

interface EcoItem {
  id: string;
  src: string;
  label: string;
  x: number;
  y: number;
  scrollThreshold: number;
}

const Floating3DItem = ({
  item,
  scrollYProgress,
}: {
  item: EcoItem;
  scrollYProgress: MotionValue<number>;
}) => {
  const opacity = useTransform(
    scrollYProgress,
    [Math.max(0, item.scrollThreshold - 0.14), item.scrollThreshold],
    [0, 1],
    { clamp: true }
  );

  const scale = useTransform(
    scrollYProgress,
    [Math.max(0, item.scrollThreshold - 0.14), item.scrollThreshold],
    [0.72, 1],
    { clamp: true }
  );

  return (
    <motion.div
      className="absolute"
      style={{
        left: `${item.x}%`,
        top: `${item.y}%`,
        opacity,
        scale,
      }}
    >
      <div className="-translate-x-1/2 -translate-y-1/2 flex flex-col items-center gap-1.5 rounded-2xl bg-black/60 border border-white/15 p-3 sm:p-3.5 shadow-[0_18px_40px_rgba(0,0,0,0.45)] backdrop-blur-md">
        <div className="w-[56px] h-[56px] sm:w-[74px] sm:h-[74px] md:w-[88px] md:h-[88px] flex items-center justify-center">
          <img
            src={item.src}
            alt={item.label}
            className="w-full h-full object-contain drop-shadow-[0_10px_18px_rgba(16,185,129,0.35)]"
            loading="lazy"
          />
        </div>
        <span className="text-[11px] sm:text-xs font-bold text-white/95 whitespace-nowrap">
          {item.label}
        </span>
      </div>
    </motion.div>
  );
};

const Integrations = () => {
  const sectionRef = useRef<HTMLElement>(null);
  const isMobile = useIsMobile();

  const { scrollYProgress } = useScroll({
    target: sectionRef,
    offset: ["start start", "end end"],
  });

  const items = useMemo<EcoItem[]>(() => {
    const raw = [
      { id: "est", src: "/images/tucango/tucan-estudiante-pin-clean.png", label: "Estudiante", mx: 18, my: 18, dx: 14, dy: 20, t: 0.12 },
      { id: "shd", src: "/images/tucango/icon-3d-shield.png", label: "SOAT Verificado", mx: 82, my: 18, dx: 86, dy: 20, t: 0.22 },
      { id: "mot", src: "/images/tucango/tucan-moto-llegando-clean.png", label: "Tucán en Camino", mx: 18, my: 82, dx: 14, dy: 78, t: 0.34 },
      { id: "pin", src: "/images/tucango/icon-3d-pin.png", label: "Mapa Florencia", mx: 82, my: 82, dx: 86, dy: 78, t: 0.44 },
      { id: "lleg", src: "/images/tucango/tucan-moto-llegada-clean.png", label: "Llegada Segura", mx: 50, my: 16, dx: 50, dy: 15, t: 0.56 },
      { id: "pay", src: "/images/tucango/icon-3d-pay.png", label: "Tarifa Justa", mx: 50, my: 84, dx: 50, dy: 85, t: 0.66 },
      { id: "adm", src: "/images/tucango/tucan-admin-bienestar-clean.png", label: "Bienestar", mx: 24, my: 50, dx: 10, dy: 50, t: 0.78 },
      { id: "via", src: "/images/tucango/tucan-moto-estudiante-clean.png", label: "Viaje Seguro", mx: 76, my: 50, dx: 90, dy: 50, t: 0.88 },
    ];
    return raw.map((r) => ({
      id: r.id,
      src: r.src,
      label: r.label,
      x: isMobile ? r.mx : r.dx,
      y: isMobile ? r.my : r.dy,
      scrollThreshold: r.t,
    }));
  }, [isMobile]);

  return (
    <section
      ref={sectionRef}
      className="relative bg-black"
      id="integrations"
      style={{ height: "230vh" }}
    >
      {/* Sticky full-screen viewport over Florencia & Uniamazonia background */}
      <div className="sticky top-0 h-screen flex items-center justify-center overflow-hidden">
        {/* Florencia / Universidad de la Amazonia Background */}
        <div className="absolute inset-0 z-0 pointer-events-none">
          <img
            src="/images/tucango/campus/sede-porvenir-sat.jpg"
            alt="Campus Universidad de la Amazonia — Florencia, Caquetá"
            className="w-full h-full object-cover opacity-40"
            loading="lazy"
          />
          <div className="absolute inset-0 bg-gradient-to-b from-black/80 via-emerald-950/55 to-black/90" />
        </div>

        {/* Center Headline & Final Action */}
        <Container className="relative z-20 text-center">
          <AnimateOnView>
            <span className="inline-flex items-center rounded-full bg-emerald-500/20 border border-emerald-400/40 px-4 py-1.5 text-xs font-bold uppercase tracking-wider text-emerald-300 mb-4">
              Ecosistema TucanGo · Florencia
            </span>
            <h2
              className="text-3xl sm:text-5xl md:text-[58px] font-extrabold text-white leading-[1.1] tracking-tight max-w-[680px] mx-auto mb-5"
              style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
            >
              Todo lo que necesitas para{" "}
              <span className="bg-gradient-to-r from-emerald-400 to-amber-300 bg-clip-text text-transparent">
                moverte seguro
              </span>{" "}
              en la U.
            </h2>
            <p className="text-base sm:text-lg text-zinc-200 max-w-[520px] mx-auto mb-7">
              Estudiantes, motoristas verificados y Bienestar Universitario conectados en tiempo real.
            </p>
            <div className="flex flex-wrap justify-center gap-3">
              <Button size="lg" asChild>
                <a href="/app">
                  Entrar a TucanGo
                  <ArrowRight className="w-5 h-5 ml-1" />
                </a>
              </Button>
            </div>
          </AnimateOnView>
        </Container>

        {/* 8 Floating 3D Project Elements */}
        <div className="absolute inset-0 z-10 w-full h-full pointer-events-none">
          {items.map((item) => (
            <Floating3DItem key={item.id} item={item} scrollYProgress={scrollYProgress} />
          ))}
        </div>
      </div>
    </section>
  );
};

export default Integrations;
