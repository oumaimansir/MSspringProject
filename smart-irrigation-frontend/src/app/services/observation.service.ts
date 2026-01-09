import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Observation } from '../models/observation';

@Injectable({
  providedIn: 'root'
})
export class ObservationService {

  private baseUrl = 'http://localhost:9095'; // Gateway

  constructor(private http: HttpClient) {}

  // POST /collecte/observations
  createObservation(obs: Observation): Observable<Observation> {
    return this.http.post<Observation>(`${this.baseUrl}/collecte/observations`, obs);
  }

  // GET /collecte/observations/{id}
  getObservation(id: number): Observable<Observation> {
    return this.http.get<Observation>(`${this.baseUrl}/collecte/observations/${id}`);
  }

  getAll(): Observable<Observation[]> {
  return this.http.get<Observation[]>(`${this.baseUrl}/collecte/observations`);
}

}
