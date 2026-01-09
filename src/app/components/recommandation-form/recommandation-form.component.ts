import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common'; // <‑‑ add this
import { RecommandationService } from '../../services/recommandation.service';
import { Recommandation } from '../../models/recommandation';

@Component({
  selector: 'app-recommandation-form',
  standalone: true,
  imports: [FormsModule, CommonModule], // <‑‑ add CommonModule here
  templateUrl: './recommandation-form.component.html',
  styleUrls: ['./recommandation-form.component.css']
})
export class RecommandationFormComponent {

  observationId?: number;
  lat = 36.8;
  lon = 10.2;

  message = '';
  isError = false;
  recommandation?: Recommandation;

  constructor(private recoService: RecommandationService) {}

  submit(): void {
    this.message = '';
    this.isError = false;
    if (!this.observationId) {
      this.message = 'Veuillez saisir un id d’observation';
      this.isError = true;
      return;
    }

    this.recoService
      .calculerRecommandation(this.observationId, this.lat, this.lon)
      .subscribe({
        next: (rec) => {
          this.recommandation = rec;
          this.message = 'Recommandation calculée avec succès';
          this.isError = false;
        },
        error: () => {
         
          this.message = 'Erreur lors du calcul de la recommandation';
          this.isError = true;
        }
      });
  }
}
