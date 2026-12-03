import { Button } from "@/components/ui/button";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { StaggerContainer } from "@/components/ui/motion/stagger";
import { useIsMobile } from "@/hooks/use-mobile";
import { AnimatePresence, motion, useMotionValue, useSpring } from "framer-motion";
import { ArrowRight, MapPin } from "lucide-react";
import { useEffect, useState } from "react";
import Container from "../../container";
import { Badge } from "../../ui/badge";

const tucanLetters = ["T", "u", "c", "a", "n"];
const goLetters = ["G", "o"];

const florenciaSlides = [
  {
    src: "/images/tucango/campus/sede-porvenir-sat.jpg",
    label: "Sede Porvenir · Universidad de la Amazonia",
  },
  {
    src: "/images/tucango/florencia-safety-map.png",
    label: "Rutas Seguras · Florencia, Caquetá",
  },
  {
    src: "/images/tucango/campus/sede-centro-sat.jpg",
    label: "Sede Centro · Universidad de la Amazonia",
  },
];

const Hero = ({ heroRef }: { heroRef?: React.RefObject<HTMLElement> | null }) => {
  const isMobile = useIsMobile();
  const [slideIndex, setSlideIndex] = useState(0);

  // Smooth mouse-reactive parallax for Florencia & Uniamazonia background
  const rawX = useMotionValue(0);
  const rawY = useMotionValue(0);
  const bgX = useSpring(rawX, { stiffness: 55, damping: 20 });
  const bgY = useSpring(rawY, { stiffness: 55, damping: 20 });

  useEffect(() => {
    const timer = setInterval(() => {
      setSlideIndex((prev) => (prev + 1) % florenciaSlides.length);
    }, 6500);
    return () => clearInterval(timer);
  }, []);

  const handleMouseMove = (e: React.MouseEvent<HTMLElement>) => {
    if (isMobile) return;
    const rect = e.currentTarget.getBoundingClientRect();
    const nx = (e.clientX - rect.left) / rect.width - 0.5;
    const ny = (e.clientY - rect.top) / rect.height - 0.5;
    rawX.set(-nx * 40);
    rawY.set(-ny * 26);
  };

  return (
    <section
      ref={heroRef}
      onMouseMove={handleMouseMove}
      className="relative min-h-screen bg-black overflow-x-clip banner-top-padding md:pb-24 lg:pb-28 pb-[60px]"
    >
      {/* Interactive Crossfading Background of Florencia & Universidad de la Amazonia */}
      <div className="absolute inset-0 z-0 overflow-hidden pointer-events-none">
        <motion.div
          style={isMobile ? {} : { x: bgX, y: bgY }}
          className="absolute -inset-10 scale-110"
        >
          <AnimatePresence mode="sync">
            <motion.img
              key={florenciaSlides[slideIndex].src}
              src={florenciaSlides[slideIndex].src}
              alt={florenciaSlides[slideIndex].label}
              initial={{ opacity: 0, scale: 1.05 }}
              animate={{ opacity: 0.45, scale: 1 }}
              exit={{ opacity: 0 }}
              transition={{ duration: 1.4, ease: "easeInOut" }}
              className="absolute inset-0 w-full h-full object-cover"
            />
          </AnimatePresence>
        </motion.div>
        <div className="absolute inset-0 bg-gradient-to-b from-black/80 via-black/50 to-black" />
        <div className="absolute inset-0 bg-[radial-gradient(ellipse_at_center,rgba(0,104,55,0.24)_0%,rgba(0,0,0,0.80)_75%)]" />
      </div>

      {/* Foreground Header & CTAs — strictly z-30 and centered */}
      <Container className="relative z-30">
        <StaggerContainer className="flex flex-wrap items-center justify-center gap-2 md:gap-4 mb-4 md:mb-6">
          <AnimateOnView>
            <Badge variant="color">Universidad de la Amazonia · Ingeniería de Sistemas</Badge>
          </AnimateOnView>
          <AnimateOnView delay={0.1}>
            <Badge variant="color">
              <span>
                Movilidad estudiantil <span className="text-white">segura</span> en el campus
              </span>
            </Badge>
          </AnimateOnView>
        </StaggerContainer>

        {/* Expressive Animated Display Wordmark — generous pr-5 prevents italic "o" clipping */}
        <AnimateOnView blur className="text-center max-w-4xl mx-auto lg:mb-8 md:mb-6 mb-5 overflow-visible" delay={0.15}>
          <h1
            className="inline-flex items-baseline justify-center select-none cursor-default text-[44px] sm:text-[68px] md:text-[86px] lg:text-[104px] font-black leading-[1.08] tracking-[-0.03em] px-2 sm:px-4 overflow-visible"
            style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
          >
            <span className="inline-flex">
              {tucanLetters.map((char, idx) => (
                <motion.span
                  key={idx}
                  whileHover={{ y: -10, scale: 1.08, color: "#34D399" }}
                  transition={{ type: "spring", stiffness: 420, damping: 16 }}
                  className="inline-block text-white drop-shadow-[0_6px_28px_rgba(16,185,129,0.28)]"
                >
                  {char}
                </motion.span>
              ))}
            </span>
            <motion.span
              whileHover={{ x: 8, scale: 1.06 }}
              transition={{ type: "spring", stiffness: 360, damping: 16 }}
              className="inline-flex items-baseline italic ml-1.5 pr-5 pb-1 bg-gradient-to-r from-[#FF3B30] via-[#E30613] to-[#FF6B6B] bg-clip-text text-transparent drop-shadow-[0_8px_30px_rgba(227,6,19,0.45)] overflow-visible"
            >
              {goLetters.map((char, idx) => (
                <motion.span
                  key={idx}
                  whileHover={{ y: -10, rotate: -4 }}
                  transition={{ type: "spring", stiffness: 450, damping: 15 }}
                  className="inline-block"
                >
                  {char}
                </motion.span>
              ))}
            </motion.span>
          </h1>
        </AnimateOnView>

        {/* Centered 2-Button CTA Row */}
        <StaggerContainer className="flex flex-col sm:flex-row items-center justify-center gap-3 sm:gap-4 mb-8 md:mb-10 px-4 sm:px-0">
          <AnimateOnView delay={0.3} className="w-full sm:w-auto">
            <Button size="lg" className="w-full sm:w-auto" asChild>
              <a href="/app">
                Abrir la App Web
                <ArrowRight className="w-5 h-5 ml-1" />
              </a>
            </Button>
          </AnimateOnView>
          <AnimateOnView delay={0.4} className="w-full sm:w-auto">
            <Button
              size="lg"
              variant="outline"
              className="w-full sm:w-auto border-white/30 text-white hover:bg-white/10 hover:text-white"
              asChild
            >
              <a href="https://github.com/Stellel-One/TucanGo" target="_blank" rel="noopener noreferrer">
                Ver en GitHub
              </a>
            </Button>
          </AnimateOnView>
        </StaggerContainer>
      </Container>

      {/* Dual 3D Blender Titanium Phones + Center Space for 3D Tucan Scroll */}
      <Container className="relative z-10">
        <div className="relative grid grid-cols-1 sm:grid-cols-2 lg:flex lg:justify-between items-center xl:gap-10 gap-8 sm:gap-6 mt-2 xl:mt-4 max-w-[1040px] mx-auto">
          {/* Left: Blender 3D Smartphone — Vista Estudiante */}
          <div className="relative z-10 mx-auto lg:mx-0">
            <AnimateOnView delay={0.45}>
              <motion.div
                whileHover={{ scale: 1.04, rotateY: 6 }}
                transition={{ type: "spring", stiffness: 260, damping: 20 }}
                className={`relative w-[220px] sm:w-[255px] md:w-[285px] lg:w-[295px] ${isMobile ? "" : "animate-float"}`}
              >
                <img
                  src="/images/tucango/hero-phone-student-3d.png"
                  alt="Celular 3D Vista Estudiante pidiendo un Tucán"
                  className="w-full h-auto object-contain drop-shadow-[0_28px_50px_rgba(5,150,105,0.38)]"
                  fetchPriority="high"
                  loading="eager"
                />
                <div className="mt-2 flex justify-center">
                  <span
                    className="inline-flex items-center gap-2 rounded-full bg-white/10 border border-emerald-400/50 px-3.5 sm:px-4 py-1.5 text-xs sm:text-[13px] font-bold tracking-wide text-white shadow-[0_8px_24px_rgba(5,150,105,0.35)] backdrop-blur-xl"
                    style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
                  >
                    <span className="h-2 w-2 rounded-full bg-emerald-400 animate-pulse shrink-0" />
                    Vista Estudiante · Pedir Tucán
                  </span>
                </div>
              </motion.div>
            </AnimateOnView>
          </div>

          {/* Right: Blender 3D Smartphone — Vista Tucán */}
          <div className="relative z-10 mx-auto lg:mx-0">
            <AnimateOnView delay={0.55}>
              <motion.div
                whileHover={{ scale: 1.04, rotateY: -6 }}
                transition={{ type: "spring", stiffness: 260, damping: 20 }}
                className={`relative w-[220px] sm:w-[255px] md:w-[285px] lg:w-[295px] ${isMobile ? "" : "animate-float-slow"}`}
              >
                <img
                  src="/images/tucango/hero-phone-tucan-3d.png"
                  alt="Celular 3D Vista Motorista Tucán con notificación de aceptar viaje"
                  className="w-full h-auto object-contain drop-shadow-[0_28px_50px_rgba(227,6,19,0.28)]"
                  fetchPriority="high"
                  loading="eager"
                />
                <div className="mt-2 flex justify-center">
                  <span
                    className="inline-flex items-center gap-2 rounded-full bg-white/10 border border-red-400/50 px-3.5 sm:px-4 py-1.5 text-xs sm:text-[13px] font-bold tracking-wide text-white shadow-[0_8px_24px_rgba(227,6,19,0.35)] backdrop-blur-xl"
                    style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
                  >
                    <span className="h-2 w-2 rounded-full bg-red-500 animate-pulse shrink-0" />
                    Vista Tucán · Solicitud Entrante
                  </span>
                </div>
              </motion.div>
            </AnimateOnView>
          </div>
        </div>

        {/* Campus location indicator */}
        <div className="mt-7 flex flex-wrap items-center justify-center gap-2 text-xs font-medium text-white/65 text-center px-2">
          <MapPin className="w-3.5 h-3.5 text-emerald-400" />
          <span>{florenciaSlides[slideIndex].label}</span>
          <div className="ml-2 flex items-center gap-1.5">
            {florenciaSlides.map((s, idx) => (
              <button
                key={s.src}
                type="button"
                aria-label={`Ver ${s.label}`}
                onClick={() => setSlideIndex(idx)}
                className={`h-1.5 rounded-full transition-all ${
                  idx === slideIndex ? "w-5 bg-emerald-400" : "w-1.5 bg-white/30 hover:bg-white/60"
                }`}
              />
            ))}
          </div>
        </div>
      </Container>
    </section>
  );
};

export default Hero;
