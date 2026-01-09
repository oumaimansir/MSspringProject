import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RecommandationsListComponent } from './recommandations-list.component';

describe('RecommandationsListComponent', () => {
  let component: RecommandationsListComponent;
  let fixture: ComponentFixture<RecommandationsListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RecommandationsListComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RecommandationsListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
