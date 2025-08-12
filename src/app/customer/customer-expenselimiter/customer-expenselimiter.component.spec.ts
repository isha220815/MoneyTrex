import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CustomerExpenselimiterComponent } from './customer-expenselimiter.component';

describe('CustomerExpenselimiterComponent', () => {
  let component: CustomerExpenselimiterComponent;
  let fixture: ComponentFixture<CustomerExpenselimiterComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [CustomerExpenselimiterComponent]
    });
    fixture = TestBed.createComponent(CustomerExpenselimiterComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
