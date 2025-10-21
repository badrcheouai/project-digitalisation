"use client";

import "../styles/globals.css";
import Link from "next/link";
import { usePathname } from "next/navigation";
import { ReactNode } from "react";

const navLinks = [
  { href: "/", label: "Vue d'ensemble" },
  { href: "/students", label: "Etudiants" },
  { href: "/requests", label: "E-guichet" },
  { href: "/it-tickets", label: "Support IT" }
];

export default function RootLayout({ children }: { children: ReactNode }) {
  const pathname = usePathname();

  return (
    <html lang="fr">
      <body>
        <header style={{ backgroundColor: "var(--primary)", color: "white" }}>
          <div className="container" style={{ display: "flex", alignItems: "center", justifyContent: "space-between" }}>
            <h1>Portail Digital Ecole</h1>
            <nav style={{ display: "flex", gap: "1rem" }}>
              {navLinks.map((link) => (
                <Link
                  key={link.href}
                  href={link.href}
                  style={{
                    padding: "0.5rem 1rem",
                    borderRadius: 6,
                    backgroundColor: pathname === link.href ? "rgba(255,255,255,0.2)" : "transparent"
                  }}
                >
                  {link.label}
                </Link>
              ))}
            </nav>
          </div>
        </header>
        <main className="container">{children}</main>
        <footer style={{ textAlign: "center", padding: "2rem 0", color: "#6b7280" }}>
          © {new Date().getFullYear()} Ecole d'ingénieurs - Transformation digitale
        </footer>
      </body>
    </html>
  );
}
