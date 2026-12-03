import Container from "@/components/container";
import { Button } from "@/components/ui/button";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { motion, MotionValue, useScroll, useTransform } from "framer-motion";
import { ArrowRight } from "lucide-react";
import { useEffect, useMemo, useRef, useState } from "react";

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
      <div className="-translate-x-1/2 -translate-y-1/2 flex flex-col items-center gap-1.5 rounded-2xl bg-black/60 border border-white/15 p-3.5 shadow-[0_18px_40px_rgba(0,0,0,0.45)] backdrop-blur-md">
        <div className="w-[74px] h-[74px] xl:w-[88px] xl:h-[88px] flex items-center justify-center">
          <img
            src={item.src}
            alt={item.label}
            className="w-full h-full object-contain drop-shadow-[0_10px_18px_rgba(16,185,129,0.35)]"
            loading="lazy"
          />
        </div>
        <span className="text-xs font-bold text-white/95 whitespace-nowrap">
          {item.label}
        </span>
      </div>
    </motion.div>
  );
};

const Integrations = () => {
  const sectionRef = useRef<HTMLElement>(null);
  const [isDesktop, setIsDesktop] = useState(false);

  useEffect(() => {
    const check = () => setIsDesktop(window.innerWidth >= 1024);
    check();
    window.addEventListener("resize", check);
    return () => window.removeEventListener("resize", check);
  }, []);

  const { scrollYProgress } = useScroll({
    target: sectionRef,
    offset: ["start start", "end end"],
  });

  const items = useMemo<EcoItem[]>(() => {
    const raw = [
      { id: "est", src: "/images/tucango/tucan-estudiante-pin-clean.webp", label: "Estudiante", dx: 13, dy: 20, t: 0.12 },
      { id: "shd", src: "/images/tucango/icon-3d-shield.webp", label: "SOAT Verificado", dx: 87, dy: 20, t: 0.22 },
      { id: "mot", src: "/images/tucango/tucan-moto-llegando-clean.webp", label: "Tucán en Camino", dx: 13, dy: 78, t: 0.34 },
      { id: "pin", src: "/images/tucango/icon-3d-pin.webp", label: "Mapa Florencia", dx: 87, dy: 78, t: 0.44 },
      { id: "lleg", src: "/images/tucango/tucan-moto-llegada-clean.webp", label: "Llegada Segura", dx: 50, dy: 15, t: 0.56 },
      { id: "pay", src: "/images/tucango/icon-3d-pay.webp", label: "Tarifa Justa", dx: 50, dy: 85, t: 0.66 },
      { id: "adm", src: "/images/tucango/tucan-admin-bienestar-clean.webp", label: "Bienestar", dx: 9, dy: 50, t: 0.78 },
      { id: "via", src: "/images/tucango/tucan-moto-estudiante-clean.webp", label: "Viaje Seguro", dx: 91, dy: 50, t: 0.88 },
    ];
    return raw.map((r) => ({
      id: r.id,
      src: r.src,
      label: r.label,
      x: r.dx,
      y: r.dy,
      scrollThreshold: r.t,
    }));
  }, []);

  return (
    <section
      ref={sectionRef}
      className="relative bg-black"
      id="integrations"
      style={isDesktop ? { height: "230vh" } : undefined}
    >
      {/* Desktop: Sticky full-screen viewport | Mobile/Tablet: Clean stacked responsive grid */}
      <div
        className={
          isDesktop
            ? "sticky top-0 h-screen flex items-center justify-center overflow-hidden"
            : "relative py-16 sm:py-20 overflow-hidden"
        }
      >
        {/* Florencia / Universidad de la Amazonia Background */}
        <div className="absolute inset-0 z-0 pointer-events-none">
          <img
            src="/images/tucango/campus/sede-porvenir-sat.webp"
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
              className="text-3xl sm:text-5xl lg:text-[56px] font-extrabold text-white leading-[1.12] tracking-tight max-w-[660px] mx-auto mb-5"
              style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
            >
              Todo lo que necesitas para{" "}
              <span className="inline-block pr-1 bg-gradient-to-r from-emerald-400 to-amber-300 bg-clip-text text-transparent">
                moverte seguro
              </span>{" "}
              por Florencia.
            </h2>
            <p className="text-sm sm:text-base md:text-lg text-zinc-200 max-w-[520px] mx-auto mb-7">
              Estudiantes, motoristas verificados y Bienestar Universitario conectados en tiempo real.
            </p>
            <div className="flex flex-wrap justify-center gap-3">
              <Button size="lg" className="w-full sm:w-auto" asChild>
                <a href="/app">
                  Entrar a TucanGo
                  <ArrowRight className="w-5 h-5 ml-1" />
                </a>
              </Button>
            </div>
          </AnimateOnView>

          {/* Mobile & Tablet clean non-overlapping 3D ecosystem grid */}
          {!isDesktop && (
            <div className="mt-10 grid grid-cols-2 sm:grid-cols-4 gap-3 sm:gap-4">
              {items.map((item) => (
                <div
                  key={item.id}
                  className="flex flex-col items-center gap-2 rounded-2xl bg-black/60 border border-white/15 p-3.5 shadow-[0_12px_28px_rgba(0,0,0,0.45)] backdrop-blur-md"
                >
                  <div className="w-16 h-16 sm:w-20 sm:h-20 flex items-center justify-center">
                    <img
                      src={item.src}
                      alt={item.label}
                      className="w-full h-full object-contain drop-shadow-[0_10px_18px_rgba(16,185,129,0.35)]"
                      loading="lazy"
                    />
                  </div>
                  <span className="text-xs font-bold text-white/95 text-center">
                    {item.label}
                  </span>
                </div>
              ))}
            </div>
          )}
        </Container>

        {/* Desktop: 8 Floating 3D Project Elements orbiting the headline */}
        {isDesktop && (
          <div className="absolute inset-0 z-10 w-full h-full pointer-events-none">
            {items.map((item) => (
              <Floating3DItem key={item.id} item={item} scrollYProgress={scrollYProgress} />
            ))}
          </div>
        )}
      </div>
    </section>
  );
};

export default Integrations;
