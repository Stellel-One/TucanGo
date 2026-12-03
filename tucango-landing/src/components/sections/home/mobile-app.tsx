import Container from "@/components/container";
import { Badge } from "@/components/ui/badge";
import { Button } from "@/components/ui/button";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { StaggerContainer } from "@/components/ui/motion/stagger";
import { useIsMobile } from "@/hooks/use-mobile";
import { motion, useMotionValue, useSpring } from "framer-motion";
import { ArrowRight, Check } from "lucide-react";

const MobileApp = () => {
  const isMobile = useIsMobile();
  const rawX = useMotionValue(0);
  const rawY = useMotionValue(0);
  const bgX = useSpring(rawX, { stiffness: 55, damping: 20 });
  const bgY = useSpring(rawY, { stiffness: 55, damping: 20 });

  const handleMouseMove = (e: React.MouseEvent<HTMLElement>) => {
    if (isMobile) return;
    const rect = e.currentTarget.getBoundingClientRect();
    const nx = (e.clientX - rect.left) / rect.width - 0.5;
    const ny = (e.clientY - rect.top) / rect.height - 0.5;
    rawX.set(-nx * 34);
    rawY.set(-ny * 22);
  };

  const features = [
    {
      title: "Acceso institucional en segundos",
      description:
        "Inicia sesión como Estudiante o Motorista Tucán y gestiona tus trayectos por toda Florencia desde cualquier celular.",
    },
    {
      title: "Respaldo de Bienestar Universitario",
      description:
        "Cada conductor pasa por verificación previa de cédula, placa y SOAT vigente para tu tranquilidad en Florencia.",
    },
    {
      title: "Tarifa estudiantil justa y transparente",
      description:
        "Conoce el valor exacto antes de abordar, con 15% de descuento estudiantil y registro de pago.",
    },
  ];

  return (
    <section
      onMouseMove={handleMouseMove}
      className="relative md:py-20 xl:py-28 py-14 bg-black overflow-hidden"
      id="mobile-app"
    >
      {/* Interactive Mouse-Reactive Florencia & Uniamazonia Campus Background */}
      <div className="absolute inset-0 z-0 pointer-events-none overflow-hidden">
        <motion.div
          style={isMobile ? {} : { x: bgX, y: bgY }}
          className="absolute -inset-8 scale-110"
        >
          <img
            src="/images/tucango/campus/sede-centro-sat.webp"
            alt="Florencia y Universidad de la Amazonia"
            className="w-full h-full object-cover opacity-35"
            loading="lazy"
          />
        </motion.div>
        <div className="absolute inset-0 bg-gradient-to-r from-black/92 via-black/75 to-black/60" />
        <div className="absolute inset-0 bg-[radial-gradient(ellipse_at_right,rgba(0,104,55,0.28)_0%,rgba(0,0,0,0.75)_70%)]" />
      </div>

      <Container className="relative z-10 flex flex-col lg:flex-row justify-between items-center lg:gap-12 xl:gap-16 gap-10">
        <StaggerContainer className="flex flex-col lg:max-w-[560px] w-full">
          <AnimateOnView once blur className="md:mb-4 mb-2">
            <Badge variant="secondary">Bienestar Universitario · Uniamazonia</Badge>
          </AnimateOnView>

          <AnimateOnView once blur delay={0.15} className="md:mb-5 mb-3">
            <h2
              className="text-2xl sm:text-4xl lg:text-[46px] font-extrabold leading-[1.12] tracking-tight text-white"
              style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
            >
              Empieza hoy a viajar seguro con respaldo de Bienestar Universitario.
            </h2>
          </AnimateOnView>

          <AnimateOnView once blur delay={0.25} className="md:mb-7 mb-5">
            <p className="text-sm sm:text-base md:text-lg text-zinc-300 leading-relaxed">
              Una experiencia pensada para la comunidad de Florencia: rápida para pedir, clara para pagar y trazable en todo momento.
            </p>
          </AnimateOnView>

          <StaggerContainer className="flex flex-col md:gap-5 gap-4 md:mb-10 mb-7 max-w-[500px]">
            {features.map((feature, index) => (
              <AnimateOnView
                once
                blur
                delay={0.35 + index * 0.08}
                key={feature.title}
                className="flex gap-3.5 items-start"
              >
                <div className="flex-shrink-0 mt-1 h-6 w-6 rounded-full bg-emerald-500/20 border border-emerald-400/50 flex items-center justify-center">
                  <Check className="w-3.5 h-3.5 text-emerald-400" />
                </div>
                <div>
                  <h3 className="text-base sm:text-lg font-bold text-white mb-1">{feature.title}</h3>
                  <p className="text-sm sm:text-base text-zinc-300 leading-relaxed">{feature.description}</p>
                </div>
              </AnimateOnView>
            ))}
          </StaggerContainer>

          <AnimateOnView once delay={0.55} className="flex flex-col sm:flex-row gap-3 w-full sm:w-auto">
            <Button size="lg" className="w-full sm:w-auto" asChild>
              <a href="/login">
                Iniciar sesión ahora
                <ArrowRight className="w-5 h-5 ml-1" />
              </a>
            </Button>
            <Button
              size="lg"
              variant="outline"
              className="w-full sm:w-auto border-white/30 text-white hover:bg-white/10 hover:text-white"
              asChild
            >
              <a href="/login">Crear cuenta</a>
            </Button>
          </AnimateOnView>
        </StaggerContainer>

        {/* Right Section: Same Blender 3D iPhone Model with Real Login Capture */}
        <AnimateOnView
          once
          blur
          delay={0.45}
          className="flex justify-center lg:justify-end"
        >
          <motion.div
            whileHover={{ scale: 1.03, rotateY: -5 }}
            transition={{ type: "spring", stiffness: 260, damping: 20 }}
            className="w-[230px] sm:w-[290px] lg:w-[340px] animate-float"
          >
            <img
              className="w-full h-auto object-contain drop-shadow-[0_32px_58px_rgba(16,185,129,0.40)]"
              src="/images/tucango/hero-phone-login-3d.webp"
              alt="Celular 3D con pantalla de inicio de sesión TucanGo"
              loading="lazy"
            />
          </motion.div>
        </AnimateOnView>
      </Container>
    </section>
  );
};

export default MobileApp;
