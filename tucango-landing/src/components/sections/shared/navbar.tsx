"use client";
import * as SheetPrimitive from "@radix-ui/react-dialog";
import { Menu, XIcon } from "lucide-react";
import React from "react";
import { Button } from "@/components/ui/button";
import { Sheet, SheetContent, SheetHeader, SheetTitle, SheetTrigger } from "@/components/ui/sheet";
import { cn } from "@/lib/utils";
import Container from "../../container";

const Navbar = () => {
  const [isOpen, setIsOpen] = React.useState(false);
  const [isScrolled, setIsScrolled] = React.useState(false);
  const scrollRafRef = React.useRef<number | null>(null);

  const handleScroll = React.useCallback(() => {
    if (scrollRafRef.current !== null) return;
    scrollRafRef.current = requestAnimationFrame(() => {
      scrollRafRef.current = null;
      setIsScrolled(window.scrollY > 24);
    });
  }, []);

  React.useEffect(() => {
    handleScroll();
    window.addEventListener("scroll", handleScroll, { passive: true });
    return () => {
      window.removeEventListener("scroll", handleScroll);
      if (scrollRafRef.current !== null) cancelAnimationFrame(scrollRafRef.current);
    };
  }, [handleScroll]);

  const closeSheet = React.useCallback(() => setIsOpen(false), []);

  const scrollToTop = (e: React.MouseEvent) => {
    e.preventDefault();
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  return (
    <header
      className={cn(
        "fixed inset-x-0 top-0 z-50 w-full transition-[padding,background-color,border-color] duration-300",
        isScrolled
          ? "border-b border-white/10 bg-black/80 py-4 backdrop-blur-md"
          : "border-b border-transparent pt-6 md:pt-10"
      )}
    >
      <Container className="flex justify-between items-center">
        <a
          href="/"
          onClick={scrollToTop}
          className="flex items-center space-x-2 w-fit shrink-0"
        >
          <img src="/images/common/logo.svg" alt="TucanGo" className="h-10 md:h-11 w-auto" />
        </a>

        {/* Mobile Menu (< sm) */}
        <div className="flex items-center gap-2 sm:hidden">
          <Button asChild size="sm" className="h-9 px-3.5 text-xs">
            <a href="/login">Entrar</a>
          </Button>
          <Sheet open={isOpen} onOpenChange={setIsOpen}>
            <SheetTrigger asChild>
              <button
                type="button"
                aria-label="Abrir menú"
                className="cursor-pointer sm:hidden text-white h-10 w-10 flex items-center justify-center"
              >
                <Menu className="w-6 h-6" />
              </button>
            </SheetTrigger>

            <SheetContent className="flex flex-col justify-between bg-black border-foreground">
              <div className="h-full flex flex-col">
                <SheetHeader className="flex flex-row justify-between border-b border-foreground">
                  <SheetTitle className="flex items-center">
                    <a
                      href="/"
                      className="flex items-center"
                      onClick={(e) => {
                        closeSheet();
                        scrollToTop(e);
                      }}
                    >
                      <img src="/images/common/logo.svg" alt="TucanGo" className="h-9 w-auto" />
                    </a>
                  </SheetTitle>
                  <SheetPrimitive.Close className="h-11 w-11 flex items-center justify-center rounded-xs opacity-70 transition-opacity hover:opacity-100">
                    <XIcon className="size-5 text-white" />
                    <span className="sr-only">Cerrar</span>
                  </SheetPrimitive.Close>
                </SheetHeader>
                <div className="px-5 py-6 flex flex-col gap-3">
                  <Button
                    asChild
                    variant="outline"
                    size="default"
                    className="w-full border-white/25 text-white hover:bg-white/10 hover:text-white"
                  >
                    <a href="/login" onClick={closeSheet}>
                      Iniciar sesión
                    </a>
                  </Button>
                  <Button asChild size="default" className="w-full">
                    <a href="/login" onClick={closeSheet}>
                      Registrarse
                    </a>
                  </Button>
                </div>
              </div>
            </SheetContent>
          </Sheet>
        </div>

        {/* Tablet & Desktop Auth Buttons (sm+) */}
        <div className="hidden sm:flex items-center gap-2.5 shrink-0">
          <Button
            asChild
            variant="outline"
            size="default"
            className="border-white/25 text-white hover:bg-white/10 hover:text-white"
          >
            <a href="/login">Iniciar sesión</a>
          </Button>
          <Button asChild size="default">
            <a href="/login">Registrarse</a>
          </Button>
        </div>
      </Container>
    </header>
  );
};

export default Navbar;
