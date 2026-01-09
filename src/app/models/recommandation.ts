export interface Recommandation {
  id?: number;
  parcelleId?: number | null;
  quantiteEau: number;
  justification: string;
  dateCalcul?: string;
}
