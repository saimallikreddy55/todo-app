export interface Note {
  id: number;
  title: string;
  body?: string;
  createdAt: string;
  updatedAt: string;
}

export interface NoteRequest {
  title: string;
  body?: string;
}
