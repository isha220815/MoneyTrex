import { Component } from '@angular/core';
import { UserServiceService } from 'src/app/user-service.service';

@Component({
  selector: 'app-customer-dashboard',
  templateUrl: './customer-dashboard.component.html',
  styleUrls: ['./customer-dashboard.component.css']
})
export class CustomerDashboardComponent {
  public username:String="";
   constructor(private userSer:UserServiceService){
    this.username=userSer.getUserInfo().name;
   }
}
