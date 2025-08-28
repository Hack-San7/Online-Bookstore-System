"use client";

import * as AlertDialog from "@radix-ui/react-alert-dialog";
import * as Collapsible from "@radix-ui/react-collapsible";
import Link from "next/link";
import {
  type ChangeEvent,
  FormEvent,
  type PropsWithChildren,
  useCallback,
  useState,
} from "react";
import { PiPaperPlaneTiltBold, PiSignInBold } from "react-icons/pi";

function OptionalFieldset({
  title,
  children,
}: PropsWithChildren<{ title: string }>) {
  const [open, setOpen] = useState(false);

  const handleChange = useCallback((e: ChangeEvent<HTMLInputElement>) => {
    return setOpen(e.currentTarget.checked);
  }, []);

  return (
    <Collapsible.Root className="" open={open}>
      <label className="flex gap-2">
        <input
          className="accent-green-700"
          onChange={handleChange}
          type="checkbox"
        />
        <span className="text-sm max-w-48">{title}</span>
      </label>

      <Collapsible.Content className="overflow-y-hidden -mx-4 px-4 data-[state=closed]:animate-collapse data-[state=open]:animate-uncollapse">
        <fieldset className="w-full grid gap-y-4 gap-x-2 grid-cols-2 my-6">
          {children}
        </fieldset>
      </Collapsible.Content>
    </Collapsible.Root>
  );
}

export default function Onboarding() {
  const [confirmationOpen, setConfirmationOpen] = useState(false);
  const [, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const handleSubmit = useCallback(async (e: FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    setLoading(true);
    setError(null);

    const formData = new FormData(e.currentTarget);
    const data = Object.fromEntries(formData.entries());

    try {
      const response = await fetch("http://localhost:8080/users/createAccount", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(data),
      });

      const result = await response.json();

      if (response.ok) {
        setConfirmationOpen(true);
      } else {
        setError(
          result.error || "An error occurred while creating the account",
        );
      }
    } catch {
      setError("Failed to connect to the server. Please try again.");
    } finally {
      setLoading(false);
    }
  }, []);

  return (
    <div className="contents">
      <form
        className="flex flex-col gap-8 w-full border border-green-950 px-4 bg-white shadow-sm rounded-sm py-4"
        onSubmit={handleSubmit}
      >
        <div className="flex flex-col gap-1">
          <h2 className="text-center font-semibold text-green-950 text-2xl">
            Welcome to Bookstore
          </h2>
          <p className="text-center text-sm text-neutral-600">
            Were so glad youre here!
          </p>
        </div>

        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded">
            {error}
          </div>
        )}

        <fieldset className="w-full grid gap-y-4 gap-x-2 grid-cols-2">
          <label className="flex flex-col gap-1 flex-1">
            <span className="uppercase text-xs font-semibold text-neutral-900">
              First Name<span className="text-amber-700">*</span>
            </span>
            <input
              className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
              name="firstName"
              placeholder="Jane"
              type="text"
              required
            />
          </label>

          <label className="flex flex-col gap-1 flex-1">
            <span className="uppercase text-xs font-semibold text-neutral-900">
              Last Name<span className="text-amber-700">*</span>
            </span>
            <input
              className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
              name="lastName"
              placeholder="Doe"
              type="text"
              required
            />
          </label>

          <label className="flex flex-col gap-1 col-span-full">
            <span className="uppercase text-xs font-semibold text-neutral-900">
              Email<span className="text-amber-700">*</span>
            </span>
            <input
              className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
              name="email"
              placeholder="janedoe@gmail.com"
              type="email"
              required
            />
          </label>

          <label className="flex flex-col gap-1 col-span-full">
            <span className="uppercase text-xs font-semibold text-neutral-900">
              Password<span className="text-amber-700">*</span>
            </span>
            <input
              className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
              name="password"
              placeholder="●●●●●●●●●●●●"
              type="password"
              minLength={12}
              required
            />
          </label>

          <label className="flex flex-col gap-1 col-span-full">
            <span className="uppercase text-xs font-semibold text-neutral-900">
              Confirm Password<span className="text-amber-700">*</span>
            </span>
            <input
              className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
              name="confirmPassword"
              placeholder="●●●●●●●●●●●●"
              type="password"
              minLength={12}
              required
            />
          </label>
        </fieldset>

        <div className="flex flex-col gap-4">
          <OptionalFieldset title="Add a Payment Method Now">
            <label className="flex flex-col gap-1 col-span-full">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                Name on Card<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="cardholder"
                placeholder="Jane Doe"
                type="text"
              />
            </label>

            <label className="flex flex-col gap-1 col-span-full">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                Card Number<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="cardNumber"
                placeholder="0000 0000 0000 0000"
                type="text"
                minLength={15}
                maxLength={19}
                pattern="[\d\s]{15,19}"
              />
            </label>

            <label className="flex flex-col gap-1">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                CVV<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="cvv"
                placeholder="456"
                type="password"
                minLength={3}
                maxLength={4}
                pattern="\d{3,4}"
              />
            </label>

            <label className="flex flex-col gap-1">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                Expiration<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm"
                name="expiration"
                placeholder="01/27"
                type="text"
                pattern="\d?\d/\d{2}"
                required
              />
            </label>
          </OptionalFieldset>

          <OptionalFieldset title="Add a Shipping Address Now">
            <label className="flex flex-col gap-1 col-span-full">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                Street Address<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="addressLine1"
                placeholder="101 Herty Drive"
                type="text"
                required
              />
            </label>

            <label className="flex flex-col gap-1 flex-1">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                Apt. or Unit
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="addressLine2"
                placeholder="Unit 301"
                type="text"
              />
            </label>

            <label className="flex flex-col gap-1 flex-1">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                City<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="city"
                placeholder="Athens"
                type="text"
                required
              />
            </label>

            <label className="flex flex-col gap-1 flex-1">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                State<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="state"
                placeholder="GA"
                type="text"
                minLength={2}
                maxLength={2}
                pattern="[a-zA-Z]{2}"
                required
              />
            </label>

            <label className="flex flex-col gap-1 flex-1">
              <span className="uppercase text-xs font-semibold text-neutral-900">
                Zip Code<span className="text-amber-700">*</span>
              </span>
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="zipCode"
                placeholder="30602"
                type="text"
                pattern="\d{5}(-\d{4})?"
                required
              />
            </label>
          </OptionalFieldset>
        </div>

        <button className="font-medium flex shadow-sm self-center items-center gap-2.5 bg-gradient-to-br from-green-900 to-green-950 border border-green-950 py-2 px-8 text-white rounded-sm">
          Create Account <PiSignInBold />
        </button>

        <p className="text-sm text-neutral-600 text-center">
          <span className="text-amber-700 font-bold">*</span> indicates a
          required field
        </p>
      </form>

      <AlertDialog.Root
        open={confirmationOpen}
        onOpenChange={setConfirmationOpen}
      >
        <AlertDialog.Portal>
          <AlertDialog.Overlay className="fixed z-50 inset-0 bg-black/60 data-[state=open]:animate-sowOverlay" />
          <AlertDialog.Content className="fixed py-4 z-50 left-1/2 top-1/2 -translate-x-1/2 flex flex-col -translate-y-1/2 bg-white w-full max-w-xs border-2 border-green-950 px-6 shadow-xl rounded-md">
            <AlertDialog.Title className="font-semibold flex items-center gap-3">
              One Last Thing <PiPaperPlaneTiltBold />
            </AlertDialog.Title>

            <AlertDialog.Description className="mb-5 mt-[15px] text-[15px] leading-normal text-mauve11">
              Before we can activate your account, we have to confirm your email
              address: check your inbox for a verification link.
            </AlertDialog.Description>

            <AlertDialog.Action asChild>
              <Link
                className="font-medium flex shadow-sm self-end items-center gap-2 text-sm bg-gradient-to-br from-green-900 to-green-950 border border-green-950 py-1.5 px-4.5 text-white rounded-sm"
                href="/"
              >
                Got It
              </Link>
            </AlertDialog.Action>
          </AlertDialog.Content>
        </AlertDialog.Portal>
      </AlertDialog.Root>
    </div>
  );
}
