import { FormEventHandler, ReactNode } from "react";

type Props = {
  title: string;
  description?: string;
  onSubmit: FormEventHandler<HTMLFormElement>;
  children: ReactNode;
  actionLabel?: string;
};

export default function FormCard({ title, description, onSubmit, children, actionLabel = "Enregistrer" }: Props) {
  return (
    <form className="card" onSubmit={onSubmit}>
      <h2 style={{ marginTop: 0 }}>{title}</h2>
      {description && <p style={{ color: "#6b7280" }}>{description}</p>}
      <div style={{ display: "grid", gap: "1rem", margin: "1rem 0" }}>{children}</div>
      <button className="primary" type="submit">
        {actionLabel}
      </button>
    </form>
  );
}
