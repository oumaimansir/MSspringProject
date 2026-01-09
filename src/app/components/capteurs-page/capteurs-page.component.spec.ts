import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CapteursPageComponent } from './capteurs-page.component';

describe('CapteursPageComponent', () => {
  let component: CapteursPageComponent;
  let fixture: ComponentFixture<CapteursPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CapteursPageComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CapteursPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
