import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ModeleService } from '../../services/modele.service';
import { ModeleAnalyse } from '../../models/modele-analyse';

@Component({
  selector: 'app-modeles-page',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './modeles-page.component.html',
  styleUrls: ['./modeles-page.component.css']
})
export class ModelesPageComponent implements OnInit {

  modeles: ModeleAnalyse[] = [];
  message = '';
  isError = false;

  constructor(private modeleService: ModeleService) {}

  ngOnInit(): void {
    this.modeleService.getModeles().subscribe({
      next: (data) => {
        this.modeles = data;
      },
      error: (err) => {
        console.error(err);
        this.message = 'Erreur lors du chargement des modèles';
        this.isError = true;
      }
    });
  }
}
