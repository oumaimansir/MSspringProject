import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common'; // <‑‑ add this
import { ObservationService } from '../../services/observation.service';
import { Observation } from '../../models/observation';

@Component({
  selector: 'app-observation-form',
  standalone: true,
  imports: [FormsModule, CommonModule], // <‑‑ add CommonModule here
  templateUrl: './observation-form.component.html',
  styleUrls: ['./observation-form.component.css']
})
export class ObservationFormComponent {
  observation: Observation = {
    
    capteurId: 1,
    valeur: 30,
    unite: 'HUMIDITE_SOL'
  };

  message = '';
   isError = false;
  lastCreatedObservation?: Observation;

  constructor(private observationService: ObservationService) {}

  submit(): void {
        this.message = '';
    this.isError = false;
    this.observationService.createObservation(this.observation).subscribe({
      next: (obs) => {
        this.lastCreatedObservation = obs;
        this.message = `Observation créée avec id=${obs.id}`;
        this.isError = false;
      },
      error: () => {
        this.message = 'Erreur lors de la création';
        this.isError = true;
      }
    });
  }
}
