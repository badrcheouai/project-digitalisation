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

type AdministrativeRequest = {
  id: string;
  type: string;
  status: string;
  submittedAt: string;
  lastUpdatedAt: string;
  comment?: string;
  student: {
    firstName: string;
    lastName: string;
  };
};

const fetcher = (url: string) => api.get(url).then((res) => res.data);

const requestTypes = [
  { value: "SCHOOL_CERTIFICATE", label: "Certificat de scolarité" },
  { value: "SCHOLARSHIP_ATTESTATION", label: "Attestation de bourse" },
  { value: "STUDENT_CARD_RENEWAL", label: "Renouvellement carte étudiant" },
  { value: "TRANSCRIPT", label: "Relevé de notes" },
  { value: "OTHER", label: "Autre" }
];

export default function RequestsPage() {
  const { data: students = [] } = useSWR<Student[]>("/students", fetcher);
  const { data: requests = [], mutate } = useSWR<AdministrativeRequest[]>(
    "/administrative-requests?status=SUBMITTED",
    fetcher
  );
  const [formValues, setFormValues] = useState({
    studentId: "",
    type: "",
    comment: ""
  });

  const handleChange = (event: ChangeEvent<HTMLInputElement | HTMLSelectElement | HTMLTextAreaElement>) => {
    const { name, value } = event.target;
    setFormValues((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    await api.post("/administrative-requests", formValues);
    setFormValues({ studentId: "", type: "", comment: "" });
    mutate();
  };

  return (
    <section className="grid" style={{ gap: "2rem" }}>
      <FormCard
        title="Soumettre une demande administrative"
        description="Les étudiants peuvent déposer leurs demandes via l'e-guichet."
        onSubmit={handleSubmit}
        actionLabel="Soumettre"
      >
        <InputField
          label="Etudiant"
          name="studentId"
          value={formValues.studentId}
          onChange={handleChange}
          as="select"
          options={students.map((student) => ({
            value: student.id,
            label: `${student.firstName} ${student.lastName}`
          }))}
        />
        <InputField
          label="Type de demande"
          name="type"
          value={formValues.type}
          onChange={handleChange}
          as="select"
          options={requestTypes}
        />
        <InputField
          label="Commentaire"
          name="comment"
          value={formValues.comment}
          onChange={handleChange}
          as="textarea"
        />
      </FormCard>

      <DataTable
        columns={[
          {
            header: "Etudiant",
            accessor: (request: AdministrativeRequest) => `${request.student.firstName} ${request.student.lastName}`
          },
          { header: "Type", accessor: (request: AdministrativeRequest) => request.type },
          { header: "Statut", accessor: (request: AdministrativeRequest) => request.status },
          {
            header: "Soumise le",
            accessor: (request: AdministrativeRequest) => new Date(request.submittedAt).toLocaleString()
          }
        ]}
        data={requests}
        emptyMessage="Aucune demande en cours."
      />
    </section>
  );
}
