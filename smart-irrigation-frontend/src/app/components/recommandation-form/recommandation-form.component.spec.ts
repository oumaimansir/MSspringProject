import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RecommandationFormComponent } from './recommandation-form.component';

describe('RecommandationFormComponent', () => {
  let component: RecommandationFormComponent;
  let fixture: ComponentFixture<RecommandationFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RecommandationFormComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RecommandationFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
