import { cn } from '@/lib/utils'
import React, { useEffect } from 'react'
import { useLocation } from 'react-router-dom'
import CTA from './sections/shared/cta'
import Footer from './sections/shared/footer'
import Navbar from './sections/shared/navbar'

interface LayoutProps {
    children: React.ReactNode
    className?: string
    hideCta?: boolean
    props?: React.HTMLAttributes<HTMLDivElement>
}

const ScrollToTop = () => {
    const { pathname } = useLocation()

    useEffect(() => {
        window.scrollTo(0, 0)
    }, [pathname])

    return null
}

const Layout = ({ children, className, hideCta = false, ...props }: LayoutProps) => {
    return (
        <main className={cn("min-h-screen", className)} {...props}>
            <ScrollToTop />
            <Navbar />
            {children}
            {!hideCta && <CTA />}
            <Footer />
        </main>
    )
}

export default Layout