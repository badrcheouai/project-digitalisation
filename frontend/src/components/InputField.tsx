import { ChangeEvent } from "react";

type Props = {
  label: string;
  name: string;
  value: string;
  onChange: (event: ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>) => void;
  type?: string;
  as?: "input" | "textarea" | "select";
  options?: { label: string; value: string }[];
};

export default function InputField({ label, name, value, onChange, type = "text", as = "input", options }: Props) {
  return (
    <label style={{ display: "flex", flexDirection: "column", fontWeight: 500 }}>
      {label}
      {as === "textarea" ? (
        <textarea
          name={name}
          value={value}
          onChange={onChange}
          style={{ marginTop: "0.5rem", padding: "0.75rem", borderRadius: 6, border: "1px solid #d1d5db" }}
          rows={4}
        />
      ) : as === "select" ? (
        <select
          name={name}
          value={value}
          onChange={onChange}
          style={{ marginTop: "0.5rem", padding: "0.75rem", borderRadius: 6, border: "1px solid #d1d5db" }}
        >
          <option value="">Sélectionner...</option>
          {options?.map((option) => (
            <option key={option.value} value={option.value}>
              {option.label}
            </option>
          ))}
        </select>
      ) : (
        <input
          type={type}
          name={name}
          value={value}
          onChange={onChange}
          style={{ marginTop: "0.5rem", padding: "0.75rem", borderRadius: 6, border: "1px solid #d1d5db" }}
        />
      )}
    </label>
  );
}
