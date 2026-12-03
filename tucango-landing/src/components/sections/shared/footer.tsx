import Container from "@/components/container";
import { AnimateOnView } from "@/components/ui/motion/animate-on-view";

const accessLinks = [
  { title: "Abrir App Web", href: "/app", external: false },
  { title: "Iniciar sesión", href: "/login", external: false },
  { title: "Políticas y Privacidad", href: "/politicas", external: false },
  { title: "Repositorio GitHub", href: "https://github.com/Stellel-One/TucanGo", external: true },
];

const Footer = () => {
  return (
    <footer className="relative bg-black text-white pt-20 pb-8 overflow-hidden border-t border-white/10">
      <div className="absolute bottom-0 left-0 pointer-events-none w-[533px] h-[601px] z-10 opacity-30">
        <img src="/images/common/footer-pattern.svg" alt="" />
      </div>

      <Container className="relative z-20">
        <div className="flex flex-col md:flex-row justify-between gap-10 mb-12">
          <div className="space-y-8 max-w-[360px]">
            <div>
              <a
                href="/"
                onClick={(e) => {
                  e.preventDefault();
                  window.scrollTo({ top: 0, behavior: "smooth" });
                }}
              >
                <img className="mb-5 h-11 w-auto" src="/images/common/logo.svg" alt="TucanGo" />
              </a>
              <p className="text-zinc-400 text-sm leading-relaxed">
                Movilidad segura en Florencia, Caquetá: motoristas verificados con SOAT vigente, PIN de abordaje y tarifas transparentes con respaldo de la Universidad de la Amazonia.
              </p>
            </div>

            <div className="space-y-1.5">
              <p className="text-white font-semibold text-sm">Universidad de la Amazonia</p>
              <p className="text-zinc-400 text-sm">
                Sede Porvenir · Ingeniería de Sistemas<br />
                Florencia, Caquetá, Colombia
              </p>
            </div>
          </div>

          <AnimateOnView once delay={0.15} className="min-w-[220px]">
            <h3 className="text-base font-bold mb-5 text-white">Acceso Rápido</h3>
            <ul className="space-y-2.5">
              {accessLinks.map((link) => (
                <li key={link.title}>
                  {link.external ? (
                    <a
                      href={link.href}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="text-zinc-400 hover:text-emerald-400 transition-colors text-sm"
                    >
                      {link.title}
                    </a>
                  ) : (
                    <a
                      href={link.href}
                      className="text-zinc-400 hover:text-emerald-400 transition-colors text-sm"
                    >
                      {link.title}
                    </a>
                  )}
                </li>
              ))}
            </ul>
          </AnimateOnView>
        </div>

        <AnimateOnView once delay={0.25} className="border-t border-white/10 pt-6 mt-8">
          <div className="flex flex-col md:flex-row justify-between items-center gap-4">
            <p className="text-sm text-zinc-400 text-center md:text-left">
              © {new Date().getFullYear()} TucanGo · Lógica &amp; Algoritmos II — Universidad de la Amazonia.
            </p>
            <div className="flex flex-wrap justify-center gap-6">
              <a href="/politicas" className="text-sm text-zinc-400 hover:text-white transition-colors">
                Políticas y Privacidad
              </a>
              <a href="/login" className="text-sm text-zinc-400 hover:text-white transition-colors">
                Iniciar sesión
              </a>
            </div>
          </div>
        </AnimateOnView>
      </Container>
    </footer>
  );
};

export default Footer;
