import { type PropsWithChildren } from "react";

export default function Login({ children }: PropsWithChildren) {
  return <main className="flex-grow flex items-center">{children}</main>;
}
