import Container from "@/components/container";
import { Button } from "@/components/ui/button";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";
import { StaggerContainer } from "@/components/ui/motion/stagger";
import { ArrowRight, CheckCircle2, KeyRound, Radio, ShieldCheck, Wallet } from "lucide-react";

const CoreFeatures = () => {
  return (
    <section className="md:pt-14 xl:pt-20 pt-10 md:pb-16 xl:pb-24 pb-12" id="core-features">
      <Container>
        {/* Focused Full-Width Florencia Safety Card with Giant 3D Tucan */}
        <AnimateOnView
          once
          y={40}
          delay={0.15}
          className="rounded-2xl sm:rounded-3xl md:rounded-[36px] p-5 sm:p-8 md:p-12 lg:p-16 overflow-hidden bg-black md:min-h-[560px] lg:min-h-[600px] relative grid lg:grid-cols-12 items-center gap-8 border border-emerald-500/25 shadow-2xl"
        >
          {/* Real Florencia Mapbox Background */}
          <div className="absolute inset-0 z-0 pointer-events-none">
            <img
              src="/images/tucango/florencia-safety-map.webp"
              alt="Mapa de rutas seguras en Florencia, Caquetá"
              className="w-full h-full object-cover opacity-55 scale-105"
              loading="lazy"
            />
            <div className="absolute inset-0 bg-gradient-to-r from-black/95 via-black/80 to-black/35" />
            <div className="absolute inset-0 bg-gradient-to-t from-black/85 via-transparent to-black/40" />
          </div>

          {/* Left Column: Rich User-Focused Info */}
          <div className="lg:col-span-7 flex flex-col justify-between items-start relative z-10">
            <StaggerContainer>
              <AnimateOnView once blur delay={0.1}>
                <span className="inline-flex items-center gap-2 rounded-full bg-emerald-500/20 border border-emerald-400/40 px-4 py-1.5 text-xs font-bold uppercase tracking-wider text-emerald-300 mb-5">
                  <ShieldCheck className="w-4 h-4" />
                  Cobertura Florencia · Sedes Uniamazonia
                </span>
              </AnimateOnView>
              <AnimateOnView once blur delay={0.2}>
                <h2
                  className="text-2xl sm:text-4xl md:text-[46px] font-extrabold text-white leading-[1.12] tracking-tight mb-4 sm:mb-5 max-w-[560px]"
                  style={{ fontFamily: "'Outfit', 'Plus Jakarta Sans', sans-serif" }}
                >
                  Llegada segura confirmada en cada viaje.
                </h2>
              </AnimateOnView>
              <AnimateOnView once delay={0.3} blur>
                <p className="text-sm sm:text-lg md:text-xl text-zinc-200 mb-6 sm:mb-7 leading-relaxed max-w-[560px]">
                  Desde que solicitas tu Tucán hasta que llegas a tu destino, validamos cada etapa: identidad del conductor, ruta real por Florencia, pago claro y calificación mutua de 1.0 a 5.0.
                </p>
              </AnimateOnView>

              <AnimateOnView once delay={0.38} className="grid grid-cols-1 sm:grid-cols-2 gap-2.5 sm:gap-3 mb-7 sm:mb-8 w-full max-w-[540px]">
                <div className="flex items-center gap-2.5 rounded-xl bg-white/10 border border-white/15 px-4 py-3 backdrop-blur-md">
                  <KeyRound className="w-5 h-5 text-emerald-400 shrink-0" />
                  <span className="text-sm font-semibold text-white">PIN de abordaje de 4 dígitos</span>
                </div>
                <div className="flex items-center gap-2.5 rounded-xl bg-white/10 border border-white/15 px-4 py-3 backdrop-blur-md">
                  <Radio className="w-5 h-5 text-emerald-400 shrink-0" />
                  <span className="text-sm font-semibold text-white">Seguimiento en vivo en mapa</span>
                </div>
                <div className="flex items-center gap-2.5 rounded-xl bg-white/10 border border-white/15 px-4 py-3 backdrop-blur-md">
                  <Wallet className="w-5 h-5 text-amber-300 shrink-0" />
                  <span className="text-sm font-semibold text-white">Efectivo, Nequi y Daviplata</span>
                </div>
                <div className="flex items-center gap-2.5 rounded-xl bg-white/10 border border-white/15 px-4 py-3 backdrop-blur-md">
                  <CheckCircle2 className="w-5 h-5 text-emerald-400 shrink-0" />
                  <span className="text-sm font-semibold text-white">SOAT y placa verificados</span>
                </div>
              </AnimateOnView>
            </StaggerContainer>

            <AnimateOnView once delay={0.45} className="flex flex-wrap gap-3">
              <Button size="lg" asChild>
                <a href="/app">
                  Abrir TucanGo Web
                  <ArrowRight className="w-5 h-5" />
                </a>
              </Button>
            </AnimateOnView>
          </div>

          {/* Right Column: Giant 3D Tucan Model */}
          <AnimateOnView
            once
            delay={0.5}
            className="lg:col-span-5 relative z-10 flex justify-center lg:justify-end"
          >
            <img
              src="/images/tucango/tucan-moto-llegada-clean.webp"
              alt="Llegada segura confirmada TucanGo"
              className="w-[230px] sm:w-[340px] md:w-[420px] lg:w-[490px] max-w-full h-auto object-contain animate-float-slow drop-shadow-[0_28px_48px_rgba(16,185,129,0.45)]"
              loading="lazy"
            />
          </AnimateOnView>
        </AnimateOnView>
      </Container>
    </section>
  );
};

export default CoreFeatures;
