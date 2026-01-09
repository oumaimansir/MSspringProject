import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RecommandationService } from '../../services/recommandation.service';
import { Recommandation } from '../../models/recommandation';

@Component({
  selector: 'app-recommandations-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './recommandations-list.component.html',
  styleUrls: ['./recommandations-list.component.css']
})
export class RecommandationsListComponent implements OnInit {

  recommandations: Recommandation[] = [];
  message = '';
  isError = false;

  constructor(private recoService: RecommandationService) {}

  ngOnInit(): void {
    this.charger();
  }

  charger(): void {
    this.recoService.getRecommandations().subscribe({
      next: (data) => {
        this.recommandations = data;
      },
      error: (err) => {
        console.error(err);
        this.message = 'Erreur lors du chargement des recommandations';
        this.isError = true;
      }
    });
  }
}
