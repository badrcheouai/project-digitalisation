"use client";

import DataTable from "@/components/DataTable";
import FormCard from "@/components/FormCard";
import InputField from "@/components/InputField";
import api from "@/lib/api";
import useSWR from "swr";
import { ChangeEvent, useState } from "react";

type Student = {
  id: string;
  firstName: string;
  lastName: string;
};

type Ticket = {
  id: string;
  subject: string;
  description: string;
  priority: string;
  status: string;
  createdAt: string;
  requester: {
    firstName: string;
    lastName: string;
  };
};

const fetcher = (url: string) => api.get(url).then((res) => res.data);

const priorities = [
  { value: "LOW", label: "Faible" },
  { value: "MEDIUM", label: "Moyenne" },
  { value: "HIGH", label: "Haute" },
  { value: "CRITICAL", label: "Critique" }
];

export default function ItTicketsPage() {
  const { data: students = [] } = useSWR<Student[]>("/students", fetcher);
  const { data: tickets = [], mutate } = useSWR<Ticket[]>("/it-tickets?status=OPEN", fetcher);
  const [formValues, setFormValues] = useState({
    requesterId: "",
    subject: "",
    description: "",
    priority: ""
  });

  const handleChange = (event: ChangeEvent<HTMLInputElement | HTMLSelectElement | HTMLTextAreaElement>) => {
    const { name, value } = event.target;
    setFormValues((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    await api.post("/it-tickets", { ...formValues, priority: formValues.priority || "LOW" });
    setFormValues({ requesterId: "", subject: "", description: "", priority: "" });
    mutate();
  };

  return (
    <section className="grid" style={{ gap: "2rem" }}>
      <FormCard
        title="Déclarer un incident IT"
        description="Le self-service permet de créer et suivre les tickets de support."
        onSubmit={handleSubmit}
        actionLabel="Créer le ticket"
      >
        <InputField
          label="Demandeur"
          name="requesterId"
          value={formValues.requesterId}
          onChange={handleChange}
          as="select"
          options={students.map((student) => ({
            value: student.id,
            label: `${student.firstName} ${student.lastName}`
          }))}
        />
        <InputField label="Objet" name="subject" value={formValues.subject} onChange={handleChange} />
        <InputField
          label="Description"
          name="description"
          value={formValues.description}
          onChange={handleChange}
          as="textarea"
        />
        <InputField
          label="Priorité"
          name="priority"
          value={formValues.priority}
          onChange={handleChange}
          as="select"
          options={priorities}
        />
      </FormCard>

      <DataTable
        columns={[
          { header: "Demandeur", accessor: (ticket: Ticket) => `${ticket.requester.firstName} ${ticket.requester.lastName}` },
          { header: "Objet", accessor: (ticket: Ticket) => ticket.subject },
          { header: "Priorité", accessor: (ticket: Ticket) => ticket.priority },
          { header: "Statut", accessor: (ticket: Ticket) => ticket.status },
          { header: "Créé le", accessor: (ticket: Ticket) => new Date(ticket.createdAt).toLocaleString() }
        ]}
        data={tickets}
        emptyMessage="Aucun ticket en cours."
      />
    </section>
  );
}
