import client from "@repo/fetch";

interface Props {
  params: Promise<{
    id: string;
  }>;
}

export default async function BookDetails({ params }: Props) {
  const result = await client.GET("/books/{id}", {
    params: { path: { id: (await params).id } },
  });

  return <p>Book details page for {result.data?.title}</p>;
}
