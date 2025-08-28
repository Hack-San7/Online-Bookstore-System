"use client";

import Link from "next/link";
import { useCallback } from "react";
import { PiStar, PiStarFill, PiStarHalfFill } from "react-icons/pi";
import { Book, useBag } from "../Bag";

function Star({ value }: { value: number }) {
  if (value >= 1) {
    return <PiStarFill />;
  }

  if (value >= 0.5) {
    return <PiStarHalfFill />;
  }

  return <PiStar />;
}

function Rating({ value }: { value: number }) {
  return (
    <figure className="flex text-amber-700 items-center text-sm">
      <Star value={value} />
      <Star value={value - 1} />
      <Star value={value - 2} />
      <Star value={value - 3} />
      <Star value={value - 4} />
      <figcaption className="text-xs pl-2 font-semibold">
        {value.toFixed(1)} / 5.0
      </figcaption>
    </figure>
  );
}

export default function SearchResult(book: Book) {
  const bag = useBag();

  const addToBag = useCallback(() => {
    bag.addItem(book);
    bag.open();
  }, [bag, book]);

  return (
    <article className="bg-white rounded-md shadow-sm flex p-1 gap-2.5">
      <figure className="w-32 bg-neutral-200 rounded-sm overflow-hidden">
        <img alt={book.title} src={book.coverPicture} />
      </figure>
      <div className="flex flex-col gap-2 w-full items-end justify-between">
        <div className="flex flex-col gap-1.5 w-full">
          <h3>
            <Link
              className="hover:underline line-clamp-2"
              href={`/book/${book.id}`}
            >
              {book.title}
            </Link>
            <span className="line-clamp-1 text-sm *:not-last:after:[--tw-content:',_']">
              {book.authors.map((author) => (
                <Link
                  className="hover:underline"
                  href={`/authors/${author.firstName}-${author.lastName}`}
                  key={`${author.firstName}-${author.lastName}`}
                >
                  {author.firstName} {author.lastName}
                </Link>
              ))}
            </span>
          </h3>

          {book.comingSoon ? (
            <p className="text-[0.625rem] bg-gradient-to-br from-indigo-800 to-violet-900 self-start rounded-md uppercase text-white font-semibold py-0.5 px-1.5">
              Coming Soon
            </p>
          ) : (
            <Rating value={book.rating} />
          )}

          <p className="text-xs line-clamp-3 text-neutral-600 max-w-prose">
            {book.description}
          </p>
        </div>

        <div className="flex w-full items-baseline justify-between">
          <p className="text-sm font-medium">${book.sellingPrice}</p>

          <button
            className="text-xs mt-1.5 shadow-sm bg-gradient-to-br from-green-900 to-green-950 border border-black text-white px-1.5 font-medium py-0.75 rounded-sm"
            onClick={addToBag}
          >
            Add to Bag
          </button>
        </div>
      </div>
    </article>
  );
}