"use client";

import * as Dropdown from "@radix-ui/react-dropdown-menu";
import Link from "next/link";
import {
  PiArchiveDuotone,
  PiClockCounterClockwiseDuotone,
  PiMagicWandDuotone,
  PiPencilSimpleDuotone,
  PiSignInBold,
  PiSignInDuotone,
  PiSignOutDuotone,
  PiUserCircleDuotone,
  PiUsersDuotone,
  PiXBold,
} from "react-icons/pi";
import * as Dialog from "@radix-ui/react-dialog";

// TODO: remove when user state is stored in database
const IS_ADMIN = true;
const IS_SIGNED_IN = true;

function SignIn() {
  return (
    <Dialog.Root>
      <Dialog.Trigger className="flex gap-2 px-2 py-0.75 hover:bg-green-950/20 border border-green-950 rounded-sm w-full items-center text-xs">
        <PiSignInDuotone className="text-green-950/70 text-sm" />
        Sign In
      </Dialog.Trigger>

      <Dialog.Portal>
        <Dialog.Overlay className="fixed inset-0 bg-neutral-950/60 data-[state=open]:animate-showOverlay" />

        <Dialog.Content className="fixed w-full max-w-xs top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 perspective-[2000px] data-[state=open]:*:animate-showDropdown">
          <form className="flex flex-col gap-10 relative py-6 items-center rounded-md bg-white px-6 w-full shadow-md border border-green-950">
            <Dialog.Title asChild>
              <h2 className="text-center font-semibold text-2xl w-full text-green-950">
                Sign In
              </h2>
            </Dialog.Title>

            <fieldset className="w-full flex flex-col gap-2">
              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="email"
                placeholder="Email"
                type="email"
                required
              />

              <input
                className="appearance-none bg-neutral-100 border border-neutral-300 rounded-sm py-2 px-3"
                name="password"
                placeholder="Password"
                type="password"
                required
              />
            </fieldset>

            <button className="font-medium flex shadow-sm items-center gap-2.5 bg-gradient-to-br from-green-900 to-green-950 border-2 border-green-950 py-1.5 px-7.5 text-white rounded-sm">
              Continue <PiSignInBold />
            </button>

            <Dialog.Close className="absolute top-3 right-3 p-1 text-sm text-neutral-700 hover:text-black hover:bg-neutral-300 rounded-full">
              <PiXBold />
            </Dialog.Close>

            <p className="contents">
              <Dialog.Close asChild>
                <Link
                  href="/onboarding"
                  className="text-sm text-center text-neutral-600 hover:underline hover:text-neutral-800"
                >
                  Dont have an account?
                </Link>
              </Dialog.Close>
            </p>
          </form>
        </Dialog.Content>
      </Dialog.Portal>
    </Dialog.Root>
  );
}

export default function User() {
  if (!IS_SIGNED_IN) {
    return <SignIn />;
  }

  return (
    <Dropdown.Root>
      <Dropdown.Trigger className="relative">
        <PiUserCircleDuotone />
      </Dropdown.Trigger>

      <Dropdown.Portal>
        <Dropdown.Content
          className="perspective-[2000] data-[state=open]:*:animate-showDropdown"
          sideOffset={4}
          alignOffset={-4}
          align="end"
        >
          <div className="shadow-lg origin-top gap-1.5 border text-green-950 border-green-950 rounded-md bg-white py-2 flex flex-col text-sm">
            <Dropdown.Group>
              <Dropdown.Item asChild>
                <Link
                  className="flex gap-3 items-center pl-3 pr-6 hover:bg-neutral-200 py-1.5"
                  href="/orders"
                >
                  <PiClockCounterClockwiseDuotone className="text-green-950/70" />
                  Order History
                </Link>
              </Dropdown.Item>
              <Dropdown.Item asChild>
                <Link
                  className="flex gap-3 items-center pl-3 pr-6 hover:bg-neutral-200 py-1.5"
                  href="/profile"
                >
                  <PiPencilSimpleDuotone className="text-green-950/70" />
                  Edit Profile
                </Link>
              </Dropdown.Item>
            </Dropdown.Group>

            {IS_ADMIN && (
              <>
                <Dropdown.Separator className="w-full bg-green-950 h-px" />

                <Dropdown.Group>
                  <Dropdown.Item asChild>
                    <Link
                      className="flex gap-3 items-center pl-3 pr-6 hover:bg-neutral-200 py-1.5"
                      href="/books"
                    >
                      <PiArchiveDuotone className="text-green-950/70" />
                      Manage Books
                    </Link>
                  </Dropdown.Item>
                  <Dropdown.Item asChild>
                    <Link
                      className="flex gap-3 items-center pl-3 pr-6 hover:bg-neutral-200 py-1.5"
                      href="/users"
                    >
                      <PiUsersDuotone className="text-green-950/70" />
                      Manage Users
                    </Link>
                  </Dropdown.Item>
                  <Dropdown.Item asChild>
                    <Link
                      className="flex gap-3 items-center pl-3 pr-6 hover:bg-neutral-200 py-1.5"
                      href="/promotions"
                    >
                      <PiMagicWandDuotone className="text-green-950/70" />
                      Manage Promotions
                    </Link>
                  </Dropdown.Item>
                </Dropdown.Group>
              </>
            )}

            <Dropdown.Separator className="w-full bg-green-950 h-px" />

            <Dropdown.Group>
              <Dropdown.Item asChild>
                <button
                  className="flex gap-3 w-full items-center pl-3 pr-6 hover:bg-amber-800/10 py-1.5 text-amber-700 font-medium"
                  type="button"
                >
                  <PiSignOutDuotone className="text-amber-700/70" />
                  Sign Out
                </button>
              </Dropdown.Item>
            </Dropdown.Group>

            <Dropdown.Arrow className="fill-green-950" />
          </div>
        </Dropdown.Content>
      </Dropdown.Portal>
    </Dropdown.Root>
  );
}