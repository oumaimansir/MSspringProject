import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ModeleAnalyse } from '../models/modele-analyse';

@Injectable({
  providedIn: 'root'
})
export class ModeleService {

  private baseUrl = 'http://localhost:9095/analyse';

  constructor(private http: HttpClient) {}

  getModeles(): Observable<ModeleAnalyse[]> {
    return this.http.get<ModeleAnalyse[]>(`${this.baseUrl}/modeles`);
  }
}
