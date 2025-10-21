"use client";

import useSWR from "swr";
import api from "@/lib/api";

type CardData = {
  title: string;
  value: string | number;
  description: string;
};

const fetcher = (url: string) => api.get(url).then((res) => res.data);

export default function DashboardCards() {
  const { data: students } = useSWR("/students", fetcher);
  const { data: pendingRequests } = useSWR("/administrative-requests?status=SUBMITTED", fetcher);
  const { data: openTickets } = useSWR("/it-tickets?status=OPEN", fetcher);

  const cards: CardData[] = [
    {
      title: "Etudiants inscrits",
      value: students?.length ?? 0,
      description: "Nombre total d'étudiants enregistrés sur la plateforme."
    },
    {
      title: "Demandes en attente",
      value: pendingRequests?.length ?? 0,
      description: "Demandes administratives nécessitant une action."
    },
    {
      title: "Tickets IT ouverts",
      value: openTickets?.length ?? 0,
      description: "Incidents techniques en cours de traitement."
    }
  ];

  return (
    <>
      {cards.map((card) => (
        <article key={card.title} className="card">
          <h2 style={{ margin: 0 }}>{card.title}</h2>
          <p style={{ fontSize: "2.5rem", margin: "0.5rem 0", fontWeight: 600 }}>{card.value}</p>
          <p style={{ margin: 0, color: "#6b7280" }}>{card.description}</p>
        </article>
      ))}
    </>
  );
}
