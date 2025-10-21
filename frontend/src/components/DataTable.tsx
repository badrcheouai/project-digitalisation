import { ReactNode } from "react";
import classNames from "classnames";

type Column<T> = {
  header: string;
  accessor: (row: T) => ReactNode;
};

type Props<T> = {
  columns: Column<T>[];
  data: T[];
  emptyMessage: string;
};

export default function DataTable<T>({ columns, data, emptyMessage }: Props<T>) {
  return (
    <div className="card">
      <table style={{ width: "100%", borderCollapse: "collapse" }}>
        <thead>
          <tr>
            {columns.map((column) => (
              <th
                key={column.header}
                style={{ textAlign: "left", padding: "0.75rem", borderBottom: "1px solid #e5e7eb" }}
              >
                {column.header}
              </th>
            ))}
          </tr>
        </thead>
        <tbody>
          {data.length === 0 && (
            <tr>
              <td colSpan={columns.length} style={{ padding: "1rem", textAlign: "center", color: "#6b7280" }}>
                {emptyMessage}
              </td>
            </tr>
          )}
          {data.map((row, rowIndex) => (
            <tr key={rowIndex} className={classNames({ odd: rowIndex % 2 === 1 })}>
              {columns.map((column) => (
                <td key={column.header} style={{ padding: "0.75rem", borderBottom: "1px solid #f3f4f6" }}>
                  {column.accessor(row)}
                </td>
              ))}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
