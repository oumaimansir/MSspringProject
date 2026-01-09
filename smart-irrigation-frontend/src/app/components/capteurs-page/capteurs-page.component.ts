import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CapteurService } from '../../services/capteur.service';
import { Capteur } from '../../models/capteur';

@Component({
  selector: 'app-capteurs-page',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './capteurs-page.component.html',
  styleUrls: ['./capteurs-page.component.css']
})
export class CapteursPageComponent implements OnInit {

  capteurs: Capteur[] = [];
  nouveauCapteur: Capteur = {
    type: '',
    parcelleId: 1,
    localisation: ''
  };

  message = '';
  isError = false;

  constructor(private capteurService: CapteurService) {}

  ngOnInit(): void {
    this.chargerCapteurs();
  }

  chargerCapteurs(): void {
    this.capteurService.getCapteurs().subscribe({
      next: (data) => {
        this.capteurs = data;
      },
      error: (err) => {
        console.error(err);
        this.message = 'Erreur lors du chargement des capteurs';
        this.isError = true;
      }
    });
  }

  ajouterCapteur(): void {
    this.message = '';
    this.isError = false;

    this.capteurService.createCapteur(this.nouveauCapteur).subscribe({
      next: (c) => {
        this.message = 'Capteur créé avec succès';
        this.capteurs.push(c);
        this.nouveauCapteur = { type: '', parcelleId: 1, localisation: '' };
      },
      error: (err) => {
        console.error(err);
        this.message = 'Erreur lors de la création du capteur';
        this.isError = true;
      }
    });
  }
}
