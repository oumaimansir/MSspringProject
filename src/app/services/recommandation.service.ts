import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Recommandation } from '../models/recommandation';

@Injectable({
  providedIn: 'root'
})
export class RecommandationService {

  private baseUrl = 'http://localhost:9095'; // Gateway

  constructor(private http: HttpClient) {}

  // POST /analyse/recommandations?observationId=&lat=&lon=
  calculerRecommandation(
    observationId: number,
    lat: number,
    lon: number
  ): Observable<Recommandation> {
    const params = new HttpParams()
      .set('observationId', observationId)
      .set('lat', lat)
      .set('lon', lon);

    return this.http.post<Recommandation>(
      `${this.baseUrl}/analyse/recommandations`,
      null,
      { params }
    );
  }

  // GET /analyse/recommandations
  getRecommandations(): Observable<Recommandation[]> {
    return this.http.get<Recommandation[]>(`${this.baseUrl}/analyse/recommandations`);
  }

}
