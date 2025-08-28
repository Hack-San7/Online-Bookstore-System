"use client";

import * as Dialog from "@radix-ui/react-dialog";
import Link from "next/link";
import React, {
  createContext,
  type PropsWithChildren,
  useCallback,
  useContext,
  useMemo,
  useState,
} from "react";
import {
  PiArrowLeftBold,
  PiArrowRightBold,
  PiMinus,
  PiPlus,
  PiToteDuotone,
  PiTrashDuotone,
} from "react-icons/pi";

export interface Book {
  id: string;
  title: string;
  authors: {
    firstName: string;
    lastName: string;
  }[];
  description?: string;
  sellingPrice: number;
  rating: number;
  subject: string;
  coverPicture?: string;
  comingSoon?: boolean;
}

interface Item {
  book: Book;
  quantity: number;
}

interface Bag {
  _dialog: [boolean, React.Dispatch<React.SetStateAction<boolean>>];
  items: Record<string, Item>;
  open: () => void;
  addItem: (book: Book) => void;
  setQuantity: (id: string, value: number) => void;
}

const context = createContext<Bag | null>(null);

export function useBag() {
  const handle = useContext(context);

  if (handle === null) {
    throw new Error(
      "`useBag()` hook must be used in a component which is a descendent of <Bag.Provider />",
    );
  }

  return handle;
}

function BagItem({ item }: { item: Item }) {
  const bag = useBag();

  const handleChange = useCallback(
    (e: React.ChangeEvent<HTMLInputElement>) => {
      bag.setQuantity(item.book.id, e.currentTarget.valueAsNumber);
    },
    [item.book.id, bag],
  );

  const decrement = useCallback(() => {
    bag.setQuantity(item.book.id, item.quantity - 1);
  }, [item.quantity, item.book.id, bag]);

  const increment = useCallback(() => {
    bag.setQuantity(item.book.id, item.quantity + 1);
  }, [item.quantity, item.book.id, bag]);

  return (
    <li className="bg-neutral-50 rounded-md flex p-1 border border-neutral-200 gap-2 w-full">
      <figure className="w-16 bg-neutral-400 rounded-sm overflow-hidden">
        <img alt={item.book.title} src={item.book.coverPicture} />
      </figure>
      <div className="flex flex-col gap-3 w-full justify-between">
        <p>
          <Link
            className="hover:underline line-clamp-2 text-sm"
            href="/book/{id}"
          >
            {item.book.title}
          </Link>
          <span className="line-clamp-1 text-xs">
            <Link className="hover:underline" href="/author/{id}">
              {item.book.authors
                .map((author) => `${author.firstName} ${author.lastName}`)
                .join(", ")}
            </Link>
          </span>
        </p>

        <div className="flex w-full items-baseline justify-between">
          <fieldset className="flex items-center">
            <button
              className="disabled:hidden border border-green-950 text-sm p-px hover:bg-green-950/10 rounded-sm"
              type="button"
              disabled={item.quantity <= 1}
              onClick={decrement}
            >
              <PiMinus />
            </button>
            <button
              className="disabled:hidden text-amber-700 text-sm border border-amber-700 p-px hover:bg-amber-800/10 rounded-sm"
              type="button"
              disabled={item.quantity > 1}
              onClick={decrement}
            >
              <PiTrashDuotone />
            </button>
            <input
              className="w-8 text-center"
              min={1}
              value={item.quantity}
              onChange={handleChange}
              type="number"
            />
            <button
              type="button"
              className="border border-green-950 text-sm p-px hover:bg-green-950/10 rounded-sm"
              onClick={increment}
            >
              <PiPlus />
            </button>
          </fieldset>

          <p className="pr-0.5">
            ${(item.book.sellingPrice * item.quantity).toFixed(2)}
          </p>
        </div>
      </div>
    </li>
  );
}

export function Trigger() {
  const bag = useBag();
  const [open, onOpenChange] = bag._dialog;

  const size = useMemo(
    () =>
      Object.values(bag.items).reduce((sum, item) => sum + item.quantity, 0),
    [bag.items],
  );

  const subtotal = useMemo(
    () =>
      Object.values(bag.items).reduce(
        (sum, item) => sum + item.book.sellingPrice * item.quantity,
        0,
      ),
    [bag.items],
  );

  return (
    <Dialog.Root open={open} onOpenChange={onOpenChange}>
      <Dialog.Trigger className="relative">
        <PiToteDuotone />
        {size > 0 && (
          <span className="text-xs font-medium bg-amber-50 rounded-full absolute min-w-3 px-0.75 left-3 -bottom-1 leading-3">
            {size > 9 ? "9+" : size}
          </span>
        )}
      </Dialog.Trigger>
      <Dialog.Portal>
        <Dialog.Overlay className="fixed inset-0 bg-neutral-950/60 data-[state=open]:animate-showOverlay" />

        <Dialog.Content className="fixed flex flex-col gap-6 shadow-xl items-start top-0 right-0 data-[state=open]:animate-slideInDialog h-full w-full max-w-xs bg-white border-l-4 border-green-950">
          <Dialog.Close className="text-xs font-medium text-neutral-600 mt-3 mx-2 hover:text-black flex gap-2 hover:bg-neutral-200 rounded-md px-2 py-0.5 items-center">
            <PiArrowLeftBold /> Continue Browsing
          </Dialog.Close>

          <Dialog.Title className="px-4 font-serif text-2xl text-green-950 font-bold">
            Your Bag
          </Dialog.Title>

          {size <= 0 && (
            <p className="text-sm text-neutral-600 px-4">Its empty (for now)</p>
          )}

          <ul className="flex flex-col px-4 gap-2 w-full flex-grow">
            {Object.entries(bag.items).map(([id, item]) => (
              <BagItem key={id} item={item} />
            ))}
          </ul>

          <div className="py-3 gap-9 flex flex-col w-full px-4 bg-neutral-200 border-t border-green-950">
            <div className="flex flex-col gap-0.5">
              <p className="flex pb-0.5 justify-between text-neutral-800">
                <span>Subtotal</span>
                <span className="font-medium">${subtotal.toFixed(2)}</span>
              </p>
              <p className="flex text-sm justify-between text-neutral-700">
                <span>Est. Shipping</span>
                <span className="font-medium">TBD</span>
              </p>
              <p className="flex text-sm justify-between text-neutral-700">
                <span>Est. Taxes</span>
                <span className="font-medium">TBD</span>
              </p>
            </div>

            {size > 0 && (
              <Dialog.Close asChild>
                <Link
                  href="/checkout"
                  className="font-medium flex shadow-sm items-center gap-2.5 bg-gradient-to-br from-green-900 to-green-950 border-2 border-green-950 py-1.5 justify-center text-white rounded-sm"
                >
                  Continue to Checkout <PiArrowRightBold />
                </Link>
              </Dialog.Close>
            )}
          </div>
        </Dialog.Content>
      </Dialog.Portal>
    </Dialog.Root>
  );
}

export function Provider({ children }: PropsWithChildren) {
  const _dialog = useState<boolean>(false);
  const [items, setItems] = useState<Record<string, Item>>({});

  const open = useCallback(() => {
    _dialog[1](true);
  }, [_dialog]);

  const addItem = useCallback((book: Book) => {
    setItems((items) => {
      if (book.id in items) {
        return {
          ...items,
          [book.id]: {
            ...items[book.id],
            quantity: items[book.id].quantity + 1,
          },
        };
      }

      return {
        ...items,
        [book.id]: {
          quantity: 1,
          book,
        },
      };
    });
  }, []);

  const setQuantity = useCallback((id: string, value: number) => {
    setItems((items) => {
      if (value <= 0) {
        return Object.fromEntries(
          Object.entries(items).filter((entry) => entry[0] !== id),
        );
      }

      return {
        ...items,
        [id]: {
          ...items[id],
          quantity: value,
        },
      };
    });
  }, []);

  return (
    <context.Provider
      value={{
        _dialog,
        items,
        open,
        addItem,
        setQuantity,
      }}
    >
      {children}
    </context.Provider>
  );
}