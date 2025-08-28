import client from "@repo/fetch";
import Link from "next/link";
import { PiArrowRightBold } from "react-icons/pi";
import Book from "./SearchResult";

export default async function Home() {
  const [bestSellers, comingSoon] = await Promise.allSettled([
    client.GET("/books/featured"),
    client.GET("/books/coming-soon"),
  ]);

  return (
    <div className="gap-8 flex flex-col">
      {bestSellers.status === "fulfilled" && bestSellers.value.data && (
        <section className="flex flex-col gap-2">
          <div className="flex justify-between items-baseline">
            <h2 className="font-serif text-lg font-bold">Best Sellers</h2>
            <Link
              className="text-xs leading-none flex items-center gap-1.5 hover:underline"
              href="/"
            >
              View More <PiArrowRightBold />
            </Link>
          </div>

          {bestSellers.value.data.map((book) => (
            <Book
              key={book.id}
              id={book.id}
              title={book.title}
              authors={book.authors}
              description={book.description}
              sellingPrice={book.sellingPrice}
              subject={book.subject}
              rating={book.rating}
              coverPicture={book.coverPicture}
            />
          ))}
        </section>
      )}

      {comingSoon.status === "fulfilled" && comingSoon.value.data && (
        <section className="flex flex-col gap-2">
          <div className="flex justify-between items-baseline">
            <h2 className="font-serif text-lg font-bold">Coming Soon</h2>
            <Link
              className="text-xs leading-none flex items-center gap-1.5 hover:underline"
              href="/"
            >
              View More <PiArrowRightBold />
            </Link>
          </div>

          {comingSoon.value.data.map((book) => (
            <Book
              key={book.id}
              id={book.id}
              title={book.title}
              authors={book.authors}
              description={book.description}
              sellingPrice={book.sellingPrice}
              subject={book.subject}
              rating={book.rating}
              coverPicture={book.coverPicture}
              comingSoon
            />
          ))}
        </section>
      )}
    </div>
  );
}