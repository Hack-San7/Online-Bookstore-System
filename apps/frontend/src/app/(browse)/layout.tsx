import { type PropsWithChildren } from "react";
import { PiMagnifyingGlass } from "react-icons/pi";

export default function BrowseLayout({ children }: PropsWithChildren) {
  return (
    <main className="contents">
      <form className="flex bg-white border border-green-950 rounded-sm overflow-hidden shadow-sm text-base">
        <label className="relative flex-grow text-green-950">
          <PiMagnifyingGlass className="absolute left-2.5 top-1/2 -translate-y-1/2" />
          <input
            className="py-1.5 pl-8 pr-2.5 w-full"
            placeholder="Search"
            type="text"
          />
        </label>

        <select className="text-white font-medium bg-green-950 py-1.5 pl-2 pr-4">
          <option>Books</option>
          <option>Authors</option>
          <option>Genres</option>
        </select>
      </form>

      <div className="flex-grow">{children}</div>
    </main>
  );
}