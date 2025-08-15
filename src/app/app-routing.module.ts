import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { ContactComponent } from './contact/contact.component';
import { AboutComponent } from './about/about.component';
import { RegistComponent } from './regist/regist.component';
import { LoginComponent } from './login/login.component';
import { CustomerDashboardComponent } from './customer/customer-dashboard/customer-dashboard.component';
import { CustomerHomeComponent } from './customer/customer-home/customer-home.component';
import { CustomertransactionComponent } from './customer/customertransaction/customertransaction.component';
import { CustomerExpenselimiterComponent } from './customer/customer-expenselimiter/customer-expenselimiter.component';
import { TransUpdateComponent } from './customer/trans-update/trans-update.component';
import { ReportComponent } from './customer/report/report.component';

const routes: Routes = [
  {path:"",component:HomeComponent},
  {path:"contact",component:ContactComponent},
  {path:"about",component:AboutComponent},
  {path:"regist",component:RegistComponent},
  {path:"login",component:LoginComponent},
  {path:"customer",component:CustomerDashboardComponent,
    children:[
      {path:"",component:CustomerHomeComponent},
      {path:"trans",component:CustomertransactionComponent},
      {path:"exp",component:CustomerExpenselimiterComponent},
      {path:"transupdate/:id",component:TransUpdateComponent},
      {path:"report",component:ReportComponent}
    ],
  }

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
