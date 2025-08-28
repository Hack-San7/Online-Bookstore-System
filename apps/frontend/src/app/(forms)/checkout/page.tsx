"use client";

import { useBag } from "@/app/Bag";
import * as AlertDialog from "@radix-ui/react-alert-dialog";
import * as Collapsible from "@radix-ui/react-collapsible";
import Link from "next/link";
import { useRouter } from "next/navigation";
import {
  type FormEvent,
  useCallback,
  useEffect,
  useMemo,
  useState,
} from "react";
import { PiArrowLeftBold, PiConfettiBold } from "react-icons/pi";

export default function Checkout() {
  const [confirmationOpen, setConfirmationOpen] = useState(false);
  const [shippingAddress, setShippingAddress] = useState<string>();
  const [paymentMethod, setPaymentMethod] = useState<string>();
  const bag = useBag();
  const router = useRouter();

  const handleSubmit = useCallback((e: FormEvent) => {
    e.preventDefault();
    setConfirmationOpen(true);
  }, []);

  const subtotal = useMemo(
    () =>
      Object.values(bag.items).reduce(
        (sum, item) => sum + item.book.sellingPrice * item.quantity,
        0,
      ),
    [bag.items],
  );

  useEffect(() => {
    if (Object.values(bag.items).length <= 0) {
      router.back();
    }
  }, [bag.items, router]);

  return (
    <div className="contents">
      <form
        className="flex flex-col gap-8 w-full border border-green-950 px-4 bg-white shadow-sm rounded-sm pt-2 pb-4"
        onSubmit={handleSubmit}
      >
        <button
          className="text-xs font-medium self-start text-neutral-600 -mx-2 hover:text-black flex gap-2 hover:bg-neutral-200 rounded-md px-2 py-0.5 items-center"
          onClick={() => router.back()}
          type="button"
        >
          <PiArrowLeftBold /> Continue Browsing
        </button>

        <h2 className="text-center font-semibold text-green-950 text-2xl">
          Checkout
        </h2>

        <ul className="bg-neutral-200 -mx-4 py-2 px-4 flex flex-col gap-3 border-b border-green-950">
          {Object.entries(bag.items).map(([key, item]) => (
            <li key={key} className="flex justify-between gap-3">
              <span className="flex flex-col">
                <span className="font-medium line-clamp-1">
                  {item.book.title}
                </span>
                <span className="text-xs">
                  {item.book.authors
                    .map((author) => `${author.firstName} ${author.lastName}`)
                    .join(", ")}
                </span>
              </span>
              <span className="flex flex-col items-end gap-px">
                <span className="text-xs w-max">
                  {item.quantity} @ ${item.book.sellingPrice.toFixed(2)}
                </span>
                <span className="font-medium">
                  ${(item.quantity * item.book.sellingPrice).toFixed(2)}
                </span>
              </span>
            </li>
          ))}
        </ul>

        <fieldset className="flex flex-col gap-1">
          <legend className="contents">
            <span className="font-semibold text-xs uppercase">
              Shipping Address<span className="text-amber-700">*</span>
            </span>
          </legend>

          <label className="flex gap-2 items-center">
            <input
              className="accent-green-700"
              name="shippingAddress"
              type="radio"
              onInput={(e) => setShippingAddress(e.currentTarget.value)}
              required
              defaultChecked
            />
            <span className="text-sm lex flex-col">
              101 Herty Drive, Athens, GA 30602
            </span>
          </label>

          <label className="flex gap-2 items-center">
            <input
              className="accent-green-700"
              name="shippingAddress"
              type="radio"
              onInput={(e) => setShippingAddress(e.currentTarget.value)}
              value="new"
              required
            />
            <span className="text-sm max-w-48">Use a New Shipping Address</span>
          </label>
        </fieldset>

        <Collapsible.Root
          className="block -mt-8"
          open={shippingAddress === "new"}
        >
          <Collapsible.Content className="overflow-y-hidden data-[state=closed]:animate-collapse -mb-1 pb-1 -mx-4 px-4 data-[state=open]:animate-uncollapse">
            <fieldset className="w-full grid gap-y-4 gap-x-2 grid-cols-2 pt-8">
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
                  name="city"
                  placeholder="30602"
                  type="text"
                  pattern="\d{5}(-\d{4})?"
                  required
                />
              </label>

              <label className="flex items-center pt-3 justify-end col-span-full gap-2 flex-1">
                <input
                  className="accent-green-700"
                  name="saveNewAddress"
                  type="checkbox"
                  required
                />
                <span className="text-sm text-neutral-900">
                  Save for Future Orders
                </span>
              </label>
            </fieldset>
          </Collapsible.Content>
        </Collapsible.Root>

        <ul className="bg-neutral-200 -mx-4 py-2 px-4 flex flex-col gap-1 border-b border-green-950">
          <li className="flex text-xs justify-between text-neutral-700">
            <span>Subtotal</span>
            <span className="font-medium">${subtotal.toFixed(2)}</span>
          </li>
          <li className="flex text-xs justify-between text-neutral-700">
            <span>Shipping</span>
            <span className="font-medium">$5.00</span>
          </li>
          <li className="flex text-xs justify-between text-neutral-700">
            <span>Taxes</span>
            <span className="font-medium">
              ${((subtotal + 5) * 0.08).toFixed(2)}
            </span>
          </li>
          <li className="flex pb-0.5 font-medium justify-between text-neutral-800">
            <span>Total</span>
            <span className="font-medium">
              ${((subtotal + 5) * 1.08).toFixed(2)}
            </span>
          </li>
        </ul>

        <fieldset className="flex flex-col gap-1">
          <legend className="contents">
            <span className="font-semibold text-xs uppercase">
              Payment Method<span className="text-amber-700">*</span>
            </span>
          </legend>

          <label className="flex gap-2 items-center">
            <input
              className="accent-green-700"
              name="paymentMethod"
              type="radio"
              onInput={(e) => setPaymentMethod(e.currentTarget.value)}
              required
              defaultChecked
            />
            <span className="text-sm lex flex-col">
              VISA &bull;&bull;&bull;9999
            </span>
          </label>

          <label className="flex gap-2 items-center">
            <input
              className="accent-green-700"
              name="paymentMethod"
              type="radio"
              onInput={(e) => setPaymentMethod(e.currentTarget.value)}
              value="new"
              required
            />
            <span className="text-sm max-w-48">Use a New Payment Method</span>
          </label>
        </fieldset>

        <Collapsible.Root
          className="block -mt-8"
          open={paymentMethod === "new"}
        >
          <Collapsible.Content className="overflow-y-hidden data-[state=closed]:animate-collapse -mb-1 pb-1 -mx-4 px-4 data-[state=open]:animate-uncollapse">
            <fieldset className="w-full grid gap-y-4 gap-x-2 grid-cols-2 pt-8">
              <label className="flex flex-col gap-1 col-span-full">
                <span className="uppercase text-xs font-semibold text-neutral-900">
                  Name on Card<span className="text-amber-700">*</span>
                </span>
                <input
                  className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                  name="cardholder"
                  placeholder="Jane Doe"
                  type="text"
                  required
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
                  maxLength={16}
                  pattern="\d{15,16}"
                  required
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
                  required
                />
              </label>
              <label className="flex flex-col gap-1">
                <span className="uppercase text-xs font-semibold text-neutral-900">
                  Expiration<span className="text-amber-700">*</span>
                </span>
                <input
                  className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                  name="expiration"
                  placeholder="01/27"
                  type="text"
                  pattern="\d?\d/\d{2}"
                  required
                />
              </label>
              <label className="flex items-center pt-3 justify-end col-span-full gap-2 flex-1">
                <input
                  className="accent-green-700"
                  name="saveNewAddress"
                  type="checkbox"
                  required
                />
                <span className="text-sm text-neutral-900">
                  Save for Future Orders
                </span>
              </label>
            </fieldset>
          </Collapsible.Content>
        </Collapsible.Root>

        <button className="font-medium flex shadow-sm self-center items-center gap-2.5 bg-gradient-to-br from-green-900 to-green-950 border border-green-950 py-2 px-8 text-white rounded-sm">
          Submit Order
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
              Congrats! <PiConfettiBold />
            </AlertDialog.Title>

            <AlertDialog.Description className="mb-5 mt-[15px] text-[15px] leading-normal text-mauve11">
              Your order has been submitted, and you can expect to receive a
              confirmation email shortly.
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