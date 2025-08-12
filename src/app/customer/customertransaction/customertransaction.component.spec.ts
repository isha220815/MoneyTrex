import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CustomertransactionComponent } from './customertransaction.component';

describe('CustomertransactionComponent', () => {
  let component: CustomertransactionComponent;
  let fixture: ComponentFixture<CustomertransactionComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [CustomertransactionComponent]
    });
    fixture = TestBed.createComponent(CustomertransactionComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
