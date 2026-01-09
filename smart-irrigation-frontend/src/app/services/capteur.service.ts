import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Capteur } from '../models/capteur';

@Injectable({
  providedIn: 'root'
})
export class CapteurService {

  private baseUrl = 'http://localhost:9095/collecte';

  constructor(private http: HttpClient) {}

  getCapteurs(): Observable<Capteur[]> {
    return this.http.get<Capteur[]>(`${this.baseUrl}/capteurs`);
  }

  createCapteur(capteur: Capteur): Observable<Capteur> {
    return this.http.post<Capteur>(`${this.baseUrl}/capteurs`, capteur);
  }
}
