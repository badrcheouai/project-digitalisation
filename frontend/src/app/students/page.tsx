"use client";

import DataTable from "@/components/DataTable";
import FormCard from "@/components/FormCard";
import InputField from "@/components/InputField";
import api from "@/lib/api";
import useSWR from "swr";
import { ChangeEvent, useState } from "react";

type Student = {
  id: string;
  registrationNumber: string;
  firstName: string;
  lastName: string;
  email: string;
  program: string;
};

const fetcher = (url: string) => api.get(url).then((res) => res.data);

export default function StudentsPage() {
  const { data = [], mutate } = useSWR<Student[]>("/students", fetcher);
  const [formValues, setFormValues] = useState({
    registrationNumber: "",
    firstName: "",
    lastName: "",
    email: "",
    program: ""
  });

  const handleChange = (event: ChangeEvent<HTMLInputElement>) => {
    const { name, value } = event.target;
    setFormValues((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    await api.post("/students", formValues);
    setFormValues({
      registrationNumber: "",
      firstName: "",
      lastName: "",
      email: "",
      program: ""
    });
    mutate();
  };

  return (
    <section className="grid" style={{ gap: "2rem" }}>
      <FormCard
        title="Ajouter un étudiant"
        description="Créer un compte pour permettre l'accès au portail digital."
        onSubmit={handleSubmit}
      >
        <InputField label="Numéro d'inscription" name="registrationNumber" value={formValues.registrationNumber} onChange={handleChange} />
        <InputField label="Prénom" name="firstName" value={formValues.firstName} onChange={handleChange} />
        <InputField label="Nom" name="lastName" value={formValues.lastName} onChange={handleChange} />
        <InputField label="Email" name="email" value={formValues.email} onChange={handleChange} type="email" />
        <InputField label="Programme" name="program" value={formValues.program} onChange={handleChange} />
      </FormCard>

      <DataTable
        columns={[
          { header: "Numéro", accessor: (student: Student) => student.registrationNumber },
          { header: "Nom complet", accessor: (student: Student) => `${student.firstName} ${student.lastName}` },
          { header: "Email", accessor: (student: Student) => student.email },
          { header: "Programme", accessor: (student: Student) => student.program }
        ]}
        data={data}
        emptyMessage="Aucun étudiant enregistré."
      />
    </section>
  );
}
