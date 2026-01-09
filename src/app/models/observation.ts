export interface Observation {
  id?: number;
  parcelleId?: number;
  capteurId: number;
  valeur: number;
  unite: string;
  date?: string;
}
