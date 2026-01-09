import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ObservationService } from '../../services/observation.service';
import { Observation } from '../../models/observation';

@Component({
  selector: 'app-observations-page',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './observations-page.component.html',
  styleUrls: ['./observations-page.component.css']
})
export class ObservationsPageComponent implements OnInit {

  observations: Observation[] = [];
  message = '';
  isError = false;

  constructor(private observationService: ObservationService) {}

  ngOnInit(): void {
    this.chargerObservations();
  }

  chargerObservations(): void {
    // suppose que tu as un endpoint GET /collecte/observations
    this.observationService.getAll().subscribe({
      next: (data) => {
        this.observations = data;
      },
      error: (err) => {
        console.error(err);
        this.message = 'Erreur lors du chargement des observations';
        this.isError = true;
      }
    });
  }
}
