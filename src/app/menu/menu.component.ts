import { Component } from '@angular/core';
import { UserServiceService } from '../user-service.service';

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent {
constructor(public userSer:UserServiceService){}
public logout(){
  this.userSer.setUserInfo({islogin:false,token:undefined});
}
}
