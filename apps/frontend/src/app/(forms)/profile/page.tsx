"use client";

import { useBag } from "@/app/Bag";
import * as Accordion from "@radix-ui/react-accordion";
import Link from "next/link";
import { useRouter } from "next/navigation";
import { useCallback, useMemo } from "react";
import { PiArrowLeftBold, PiCaretDownBold } from "react-icons/pi";

function Book() {
  const id = useMemo(() => crypto.randomUUID(), []);
  const price = useMemo(() => Number((Math.random() * 25 + 5).toFixed(2)), []);
  const bag = useBag();

  const addToBag = useCallback(() => {
    bag.addItem({
      id,
      authors: [
        {
          firstName: "Author",
          lastName: "",
        },
      ],
      title: "Book Title",
      sellingPrice: price,
      rating: 0,
      subject: "",
    });
    bag.open();
  }, [price, bag, id]);

  return (
    <li className="rounded-md flex p-1 gap-2 w-full bg-neutral-100 mb-2">
      <figure className="w-16 bg-neutral-400 rounded-sm"></figure>
      <div className="flex flex-col gap-1 w-full justify-between">
        <p>
          <Link
            className="hover:underline line-clamp-1 text-sm"
            href="/book/{id}"
          >
            Book Title
          </Link>
          <span className="line-clamp-1 text-xs">
            <Link className="hover:underline" href="/author/{id}">
              Author
            </Link>
          </span>
        </p>

        <div className="flex w-full items-end justify-between">
          <button
            className="text-xs mt-1.5 shadow-sm bg-gradient-to-br from-green-900 to-green-950 border border-black text-white px-1.5 font-medium py-0.75 rounded-sm"
            onClick={addToBag}
            type="button"
          >
            Add to Bag
          </button>

          <p className="flex flex-col items-end gap-1">
            <span className="text-xs">1 @ ${price.toFixed(2)}</span>
            <span className="font-medium leading-none">
              ${price.toFixed(2)}
            </span>
          </p>
        </div>
      </div>
    </li>
  );
}

export default function OrderHistory() {
  const router = useRouter();

  return (
    <div className="flex flex-col gap-8 w-full border border-green-950 bg-white shadow-sm rounded-sm pt-2 pb-4">
      <button
        className="text-xs font-medium self-start text-neutral-600 mx-2 hover:text-black flex gap-2 hover:bg-neutral-200 rounded-md px-2 py-0.5 items-center"
        onClick={() => router.back()}
        type="button"
      >
        <PiArrowLeftBold /> Continue Browsing
      </button>

      <h2 className="text-center font-semibold text-green-950 text-2xl px-4">
        Order History
      </h2>

      <Accordion.Root type="single" collapsible>
        <Accordion.Item value="first">
          <Accordion.Header>
            <Accordion.Trigger className="font-medium data-[state=open]:border-t border-green-950 hover:bg-green-950/20 px-4 py-3 [&[data-state=open]>span]:rotate-x-180 w-full text-sm flex items-center justify-between">
              July 6, 2025
              <span className="block transition-transform">
                <PiCaretDownBold />
              </span>
            </Accordion.Trigger>
          </Accordion.Header>
          <Accordion.Content className="overflow-y-hidden data-[state=closed]:animate-collapse px-4 data-[state=open]:animate-uncollapse">
            <Book />
            <Book />
            <Book />
            <ul className="bg-neutral-200 -mx-4 py-2 px-4 flex flex-col gap-1 border-b border-green-950">
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Subtotal</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Shipping</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Taxes</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex pb-0.5 font-medium justify-between text-neutral-800">
                <span>Total</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Visa &bull;&bull;&bull;9999</span>
                <span className="font-medium">($0.00)</span>
              </li>
            </ul>
          </Accordion.Content>
        </Accordion.Item>

        <Accordion.Item value="second">
          <Accordion.Header>
            <Accordion.Trigger className="font-medium data-[state=open]:border-t border-green-950 hover:bg-green-950/20 px-4 py-3 [&[data-state=open]>span]:rotate-x-180 w-full text-sm flex items-center justify-between">
              June 30, 2025
              <span className="block transition-transform">
                <PiCaretDownBold />
              </span>
            </Accordion.Trigger>
          </Accordion.Header>
          <Accordion.Content className="overflow-y-hidden data-[state=closed]:animate-collapse px-4 data-[state=open]:animate-uncollapse">
            <Book />
            <Book />
            <Book />
            <Book />
            <Book />
            <ul className="bg-neutral-200 -mx-4 py-2 px-4 flex flex-col gap-1 border-b border-green-950">
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Subtotal</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Shipping</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Taxes</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex pb-0.5 font-medium justify-between text-neutral-800">
                <span>Total</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Visa &bull;&bull;&bull;9999</span>
                <span className="font-medium">($0.00)</span>
              </li>
            </ul>
          </Accordion.Content>
        </Accordion.Item>

        <Accordion.Item value="third">
          <Accordion.Header>
            <Accordion.Trigger className="font-medium data-[state=open]:border-t border-green-950 hover:bg-green-950/20 px-4 py-3 [&[data-state=open]>span]:rotate-x-180 w-full text-sm flex items-center justify-between">
              June 2, 2025
              <span className="block transition-transform">
                <PiCaretDownBold />
              </span>
            </Accordion.Trigger>
          </Accordion.Header>
          <Accordion.Content className="overflow-y-hidden data-[state=closed]:animate-collapse px-4 data-[state=open]:animate-uncollapse">
            <Book />
            <ul className="bg-neutral-200 -mx-4 py-2 px-4 flex flex-col gap-1 border-b border-green-950">
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Subtotal</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Shipping</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Taxes</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex pb-0.5 font-medium justify-between text-neutral-800">
                <span>Total</span>
                <span className="font-medium">$0.00</span>
              </li>
              <li className="flex text-xs justify-between text-neutral-700">
                <span>Visa &bull;&bull;&bull;9999</span>
                <span className="font-medium">($0.00)</span>
              </li>
            </ul>
          </Accordion.Content>
        </Accordion.Item>
      </Accordion.Root>
    </div>
  );
}
