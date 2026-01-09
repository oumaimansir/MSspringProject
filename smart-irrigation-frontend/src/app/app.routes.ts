import { Routes } from '@angular/router';
import { ObservationFormComponent } from './components/observation-form/observation-form.component';
import { RecommandationFormComponent } from './components/recommandation-form/recommandation-form.component';
import { CapteursPageComponent } from './components/capteurs-page/capteurs-page.component';
import { ModelesPageComponent } from './components/modeles-page/modeles-page.component';
import { ObservationsPageComponent } from './components/observations-page/observations-page.component';
import { RecommandationsListComponent } from './components/recommandations-list/recommandations-list.component';

export const routes: Routes = [
  { path: '', redirectTo: 'observations', pathMatch: 'full' },
  { path: 'observations', component: ObservationFormComponent },
  { path: 'recommandations', component: RecommandationFormComponent },
  { path: 'observations/liste', component: ObservationsPageComponent },
   { path: 'recommandations/liste', component: RecommandationsListComponent },
  { path: 'capteurs', component: CapteursPageComponent },
  { path: 'modeles', component: ModelesPageComponent },
  { path: '**', redirectTo: 'observations' }
];
