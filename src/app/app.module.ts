import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HomeComponent } from './home/home.component';
import { AboutComponent } from './about/about.component';
import { ContactComponent } from './contact/contact.component';
import { LoginComponent } from './login/login.component';
import { RegistComponent } from './regist/regist.component';
import { MenuComponent } from './menu/menu.component';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { CustomerHomeComponent } from './customer/customer-home/customer-home.component';
import { CustomerDashboardComponent } from './customer/customer-dashboard/customer-dashboard.component';
import { CustomertransactionComponent } from './customer/customertransaction/customertransaction.component';
import { CustomerExpenselimiterComponent } from './customer/customer-expenselimiter/customer-expenselimiter.component';
import { TransUpdateComponent } from './customer/trans-update/trans-update.component';
import { ReportComponent } from './customer/report/report.component'

@NgModule({
  declarations: [
    AppComponent,
    HomeComponent,
    AboutComponent,
    ContactComponent,
    LoginComponent,
    RegistComponent,
    MenuComponent,
    CustomerHomeComponent,
    CustomerDashboardComponent,
    CustomertransactionComponent,
    CustomerExpenselimiterComponent,
    TransUpdateComponent,
    ReportComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
